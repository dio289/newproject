package com.manufacture.ops.modules.spare.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.manufacture.ops.common.api.ApiResponse;
import com.manufacture.ops.common.api.PageResponse;
import com.manufacture.ops.common.logging.OperationLog;
import com.manufacture.ops.modules.spare.entity.SpareApply;
import com.manufacture.ops.modules.spare.entity.SparePart;
import com.manufacture.ops.modules.spare.entity.SparePartCategory;
import com.manufacture.ops.modules.spare.entity.SpareStockIn;
import com.manufacture.ops.modules.spare.entity.SpareStockOut;
import com.manufacture.ops.modules.spare.service.SpareService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/spare")
@RequiredArgsConstructor
public class SpareController {

    private final SpareService spareService;

    @GetMapping("/categories")
    public ApiResponse<List<SparePartCategory>> categories() {
        return ApiResponse.success(spareService.listCategories());
    }

    @GetMapping("/parts")
    public ApiResponse<PageResponse<Map<String, Object>>> parts(@RequestParam(defaultValue = "1") long current,
                                                                @RequestParam(defaultValue = "10") long size,
                                                                @RequestParam(required = false) String keyword,
                                                                @RequestParam(required = false) Long categoryId) {
        Page<Map<String, Object>> page = spareService.pageParts(current, size, keyword, categoryId);
        return ApiResponse.success(PageResponse.<Map<String, Object>>builder()
                .records(page.getRecords())
                .total(page.getTotal())
                .current(page.getCurrent())
                .size(page.getSize())
                .build());
    }

    @GetMapping("/applies")
    public ApiResponse<List<SpareApply>> applies() {
        return ApiResponse.success(spareService.listApplies());
    }

    @GetMapping("/warnings")
    public ApiResponse<List<Map<String, Object>>> warnings() {
        return ApiResponse.success(spareService.stockWarnings());
    }

    @PostMapping("/parts")
    @OperationLog(module = "备件档案", type = "新增")
    public ApiResponse<Void> savePart(@RequestBody SparePart part) {
        spareService.savePart(part);
        return ApiResponse.success("保存成功", null);
    }

    @PostMapping("/stock-in")
    @OperationLog(module = "备件入库", type = "入库")
    public ApiResponse<Void> stockIn(@RequestBody SpareStockIn stockIn) {
        spareService.stockIn(stockIn);
        return ApiResponse.success("入库成功", null);
    }

    @PostMapping("/stock-out")
    @OperationLog(module = "备件出库", type = "出库")
    public ApiResponse<Void> stockOut(@RequestBody SpareStockOut stockOut) {
        spareService.stockOut(stockOut);
        return ApiResponse.success("出库成功", null);
    }

    @PostMapping("/apply")
    @OperationLog(module = "备件申请", type = "申请")
    public ApiResponse<Void> apply(@RequestBody SpareApply apply) {
        spareService.apply(apply);
        return ApiResponse.success("申请成功", null);
    }

    @PutMapping("/apply/{id}/approve")
    @OperationLog(module = "备件申请", type = "审批")
    public ApiResponse<Void> approve(@PathVariable Long id, @RequestParam String approveBy) {
        spareService.approve(id, approveBy);
        return ApiResponse.success("审批成功", null);
    }
}
