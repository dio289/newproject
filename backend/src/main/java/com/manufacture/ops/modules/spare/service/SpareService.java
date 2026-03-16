package com.manufacture.ops.modules.spare.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.manufacture.ops.modules.spare.entity.SpareApply;
import com.manufacture.ops.modules.spare.entity.SparePart;
import com.manufacture.ops.modules.spare.entity.SparePartCategory;
import com.manufacture.ops.modules.spare.entity.SpareStock;
import com.manufacture.ops.modules.spare.entity.SpareStockIn;
import com.manufacture.ops.modules.spare.entity.SpareStockOut;

import java.util.List;
import java.util.Map;

public interface SpareService {
    List<SparePartCategory> listCategories();

    Page<Map<String, Object>> pageParts(long current, long size, String keyword, Long categoryId);

    List<SpareApply> listApplies();

    List<Map<String, Object>> stockWarnings();

    void savePart(SparePart part);

    void stockIn(SpareStockIn stockIn);

    void stockOut(SpareStockOut stockOut);

    void apply(SpareApply apply);

    void approve(Long applyId, String approveBy);
}
