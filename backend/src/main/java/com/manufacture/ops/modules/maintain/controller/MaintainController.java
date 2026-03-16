package com.manufacture.ops.modules.maintain.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.manufacture.ops.common.api.ApiResponse;
import com.manufacture.ops.common.api.PageResponse;
import com.manufacture.ops.common.logging.OperationLog;
import com.manufacture.ops.modules.maintain.entity.MaintainAcceptance;
import com.manufacture.ops.modules.maintain.entity.MaintainFaultType;
import com.manufacture.ops.modules.maintain.entity.MaintainRepairOrder;
import com.manufacture.ops.modules.maintain.service.MaintainService;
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
@RequestMapping("/api/maintain")
@RequiredArgsConstructor
public class MaintainController {

    private final MaintainService maintainService;

    @GetMapping("/fault-types")
    public ApiResponse<List<MaintainFaultType>> faultTypes() {
        return ApiResponse.success(maintainService.listFaultTypes());
    }

    @GetMapping("/orders")
    public ApiResponse<PageResponse<MaintainRepairOrder>> orders(@RequestParam(defaultValue = "1") long current,
                                                                 @RequestParam(defaultValue = "10") long size,
                                                                 @RequestParam(required = false) String keyword,
                                                                 @RequestParam(required = false) String status,
                                                                 @RequestParam(required = false) Long assigneeId) {
        Page<MaintainRepairOrder> page = maintainService.pageOrders(current, size, keyword, status, assigneeId);
        return ApiResponse.success(PageResponse.<MaintainRepairOrder>builder()
                .records(page.getRecords())
                .total(page.getTotal())
                .current(page.getCurrent())
                .size(page.getSize())
                .build());
    }

    @GetMapping("/orders/{id}")
    public ApiResponse<Map<String, Object>> detail(@PathVariable Long id) {
        return ApiResponse.success(maintainService.getOrderDetail(id));
    }

    @PostMapping("/orders")
    @OperationLog(module = "维修工单", type = "创建")
    public ApiResponse<Void> save(@RequestBody MaintainRepairOrder order) {
        maintainService.saveOrder(order);
        return ApiResponse.success("创建成功", null);
    }

    @PutMapping("/orders/{id}/dispatch")
    @OperationLog(module = "维修工单", type = "派单")
    public ApiResponse<Void> dispatch(@PathVariable Long id, @RequestBody MaintainRepairOrder order) {
        maintainService.dispatchOrder(id, order);
        return ApiResponse.success("派单成功", null);
    }

    @PutMapping("/orders/{id}/process")
    @OperationLog(module = "维修工单", type = "处理")
    public ApiResponse<Void> process(@PathVariable Long id, @RequestBody MaintainRepairOrder order) {
        maintainService.processOrder(id, order);
        return ApiResponse.success("处理成功", null);
    }

    @PutMapping("/orders/{id}/accept")
    @OperationLog(module = "维修工单", type = "验收")
    public ApiResponse<Void> accept(@PathVariable Long id, @RequestBody MaintainAcceptance acceptance) {
        maintainService.acceptOrder(id, acceptance);
        return ApiResponse.success("验收成功", null);
    }
}
