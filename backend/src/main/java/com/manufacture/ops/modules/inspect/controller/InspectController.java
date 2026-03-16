package com.manufacture.ops.modules.inspect.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.manufacture.ops.common.api.ApiResponse;
import com.manufacture.ops.common.api.PageResponse;
import com.manufacture.ops.common.logging.OperationLog;
import com.manufacture.ops.modules.inspect.entity.InspectException;
import com.manufacture.ops.modules.inspect.entity.InspectPlan;
import com.manufacture.ops.modules.inspect.entity.InspectPoint;
import com.manufacture.ops.modules.inspect.entity.InspectRecord;
import com.manufacture.ops.modules.inspect.entity.InspectRoute;
import com.manufacture.ops.modules.inspect.entity.InspectTask;
import com.manufacture.ops.modules.inspect.service.InspectService;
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
@RequestMapping("/api/inspect")
@RequiredArgsConstructor
public class InspectController {

    private final InspectService inspectService;

    @GetMapping("/routes")
    public ApiResponse<List<InspectRoute>> routes() {
        return ApiResponse.success(inspectService.listRoutes());
    }

    @GetMapping("/points")
    public ApiResponse<List<InspectPoint>> points(@RequestParam(required = false) Long routeId) {
        return ApiResponse.success(inspectService.listPoints(routeId));
    }

    @GetMapping("/plans")
    public ApiResponse<List<InspectPlan>> plans() {
        return ApiResponse.success(inspectService.listPlans());
    }

    @GetMapping("/tasks")
    public ApiResponse<PageResponse<InspectTask>> tasks(@RequestParam(defaultValue = "1") long current,
                                                        @RequestParam(defaultValue = "10") long size,
                                                        @RequestParam(required = false) String keyword,
                                                        @RequestParam(required = false) String status) {
        Page<InspectTask> page = inspectService.pageTasks(current, size, keyword, status);
        return ApiResponse.success(PageResponse.<InspectTask>builder()
                .records(page.getRecords())
                .total(page.getTotal())
                .current(page.getCurrent())
                .size(page.getSize())
                .build());
    }

    @GetMapping("/tasks/{id}")
    public ApiResponse<Map<String, Object>> detail(@PathVariable Long id) {
        return ApiResponse.success(inspectService.getTaskDetail(id));
    }

    @PostMapping("/tasks")
    @OperationLog(module = "巡检任务", type = "创建")
    public ApiResponse<Void> saveTask(@RequestBody InspectTask task) {
        inspectService.saveTask(task);
        return ApiResponse.success("创建成功", null);
    }

    @PostMapping("/records")
    @OperationLog(module = "巡检记录", type = "录入")
    public ApiResponse<Void> saveRecord(@RequestBody InspectRecord record) {
        inspectService.saveRecord(record);
        return ApiResponse.success("记录成功", null);
    }

    @PostMapping("/exceptions")
    @OperationLog(module = "巡检异常", type = "上报")
    public ApiResponse<Void> saveException(@RequestBody InspectException exceptionInfo) {
        inspectService.saveException(exceptionInfo);
        return ApiResponse.success("异常已上报", null);
    }

    @PutMapping("/exceptions/{id}/transfer-order")
    @OperationLog(module = "巡检异常", type = "转工单")
    public ApiResponse<Void> transfer(@PathVariable Long id) {
        inspectService.transferExceptionToOrder(id);
        return ApiResponse.success("已转维修工单", null);
    }
}
