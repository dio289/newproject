package com.manufacture.ops.modules.spare.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.manufacture.ops.common.exception.BusinessException;
import com.manufacture.ops.modules.spare.entity.SpareApply;
import com.manufacture.ops.modules.spare.entity.SparePart;
import com.manufacture.ops.modules.spare.entity.SparePartCategory;
import com.manufacture.ops.modules.spare.entity.SpareStock;
import com.manufacture.ops.modules.spare.entity.SpareStockIn;
import com.manufacture.ops.modules.spare.entity.SpareStockOut;
import com.manufacture.ops.modules.spare.mapper.SpareApplyMapper;
import com.manufacture.ops.modules.spare.mapper.SparePartCategoryMapper;
import com.manufacture.ops.modules.spare.mapper.SparePartMapper;
import com.manufacture.ops.modules.spare.mapper.SpareStockInMapper;
import com.manufacture.ops.modules.spare.mapper.SpareStockMapper;
import com.manufacture.ops.modules.spare.mapper.SpareStockOutMapper;
import com.manufacture.ops.modules.spare.service.SpareService;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SpareServiceImpl implements SpareService {

    private final SparePartCategoryMapper categoryMapper;
    private final SparePartMapper partMapper;
    private final SpareStockMapper stockMapper;
    private final SpareStockInMapper stockInMapper;
    private final SpareStockOutMapper stockOutMapper;
    private final SpareApplyMapper applyMapper;

    @Override
    public List<SparePartCategory> listCategories() {
        return categoryMapper.selectList(new LambdaQueryWrapper<SparePartCategory>().eq(SparePartCategory::getStatus, 1).orderByAsc(SparePartCategory::getSort));
    }

    @Override
    public Page<Map<String, Object>> pageParts(long current, long size, String keyword, Long categoryId) {
        Page<SparePart> page = new Page<>(current, size);
        partMapper.selectPage(page, new LambdaQueryWrapper<SparePart>()
                .and(StringUtils.isNotBlank(keyword), w -> w.like(SparePart::getPartNo, keyword).or().like(SparePart::getPartName, keyword))
                .eq(categoryId != null, SparePart::getCategoryId, categoryId)
                .orderByDesc(SparePart::getId));
        List<Map<String, Object>> records = page.getRecords().stream().map(part -> Map.<String, Object>of(
                "part", part,
                "stock", stockMapper.selectByPartId(part.getId())
        )).collect(Collectors.toList());
        Page<Map<String, Object>> result = new Page<>(current, size, page.getTotal());
        result.setRecords(records);
        return result;
    }

    @Override
    public List<SpareApply> listApplies() {
        return applyMapper.selectList(new LambdaQueryWrapper<SpareApply>().orderByDesc(SpareApply::getId));
    }

    @Override
    public List<Map<String, Object>> stockWarnings() {
        return partMapper.selectList(new LambdaQueryWrapper<SparePart>().orderByAsc(SparePart::getId)).stream()
                .map(part -> Map.<String, Object>of("part", part, "stock", stockMapper.selectByPartId(part.getId())))
                .filter(item -> {
                    SparePart part = (SparePart) item.get("part");
                    SpareStock stock = (SpareStock) item.get("stock");
                    return stock != null && stock.getAvailableQty() != null && stock.getAvailableQty() <= part.getSafetyStock();
                })
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void savePart(SparePart part) {
        partMapper.insert(part);
        SpareStock stock = new SpareStock();
        stock.setPartId(part.getId());
        stock.setCurrentQty(0);
        stock.setFrozenQty(0);
        stock.setAvailableQty(0);
        stock.setWarningFlag(1);
        stockMapper.insert(stock);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void stockIn(SpareStockIn stockIn) {
        stockIn.setInTime(LocalDateTime.now());
        stockInMapper.insert(stockIn);
        SpareStock stock = requireStock(stockIn.getPartId());
        stock.setCurrentQty(stock.getCurrentQty() + stockIn.getQty());
        stock.setAvailableQty(stock.getCurrentQty() - stock.getFrozenQty());
        stock.setLastInTime(LocalDateTime.now());
        stock.setWarningFlag(stock.getAvailableQty() <= 0 ? 1 : 0);
        stockMapper.updateById(stock);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void stockOut(SpareStockOut stockOut) {
        SpareStock stock = requireStock(stockOut.getPartId());
        if (stock.getAvailableQty() < stockOut.getQty()) {
            throw new BusinessException("Insufficient available stock");
        }
        stockOut.setOutTime(LocalDateTime.now());
        stockOutMapper.insert(stockOut);
        stock.setCurrentQty(stock.getCurrentQty() - stockOut.getQty());
        stock.setAvailableQty(stock.getCurrentQty() - stock.getFrozenQty());
        stock.setLastOutTime(LocalDateTime.now());
        stockMapper.updateById(stock);
    }

    @Override
    public void apply(SpareApply apply) {
        apply.setApplyNo("LL" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")));
        apply.setStatus("PENDING");
        applyMapper.insert(apply);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void approve(Long applyId, String approveBy) {
        SpareApply apply = applyMapper.selectById(applyId);
        apply.setStatus("APPROVED");
        apply.setApproveBy(approveBy);
        apply.setApproveTime(LocalDateTime.now());
        applyMapper.updateById(apply);

        SpareStockOut stockOut = new SpareStockOut();
        stockOut.setPartId(apply.getPartId());
        stockOut.setQty(apply.getQty());
        stockOut.setOutType("APPLY");
        stockOut.setOrderId(apply.getOrderId());
        stockOut.setOperator(approveBy);
        stockOut(stockOut);
    }

    private SpareStock requireStock(Long partId) {
        SpareStock stock = stockMapper.selectByPartId(partId);
        if (stock == null) {
            throw new BusinessException("Stock record not found");
        }
        return stock;
    }
}