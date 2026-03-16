package com.manufacture.ops.modules.pm.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.manufacture.ops.common.api.ApiResponse;
import com.manufacture.ops.common.api.PageResponse;
import com.manufacture.ops.common.logging.OperationLog;
import com.manufacture.ops.modules.pm.entity.PmPlan;
import com.manufacture.ops.modules.pm.entity.PmTask;
import com.manufacture.ops.modules.pm.entity.PmTemplate;
import com.manufacture.ops.modules.pm.service.PmService;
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
@RequestMapping("/api/pm")
@RequiredArgsConstructor
public class PmController {

    private final PmService pmService;

    @GetMapping("/templates")
    public ApiResponse<List<PmTemplate>> templates() {
        return ApiResponse.success(pmService.listTemplates());
    }

    @GetMapping("/plans")
    public ApiResponse<List<PmPlan>> plans() {
        return ApiResponse.success(pmService.listPlans());
    }

    @GetMapping("/tasks")
    public ApiResponse<PageResponse<PmTask>> tasks(@RequestParam(defaultValue = "1") long current,
                                                   @RequestParam(defaultValue = "10") long size,
                                                   @RequestParam(required = false) String keyword,
                                                   @RequestParam(required = false) String status) {
        Page<PmTask> page = pmService.pageTasks(current, size, keyword, status);
        return ApiResponse.success(PageResponse.<PmTask>builder()
                .records(page.getRecords())
                .total(page.getTotal())
                .current(page.getCurrent())
                .size(page.getSize())
                .build());
    }

    @GetMapping("/tasks/{id}")
    public ApiResponse<Map<String, Object>> detail(@PathVariable Long id) {
        return ApiResponse.success(pmService.getTaskDetail(id));
    }

    @PostMapping("/templates")
    @OperationLog(module = "保养模板", type = "新增")
    public ApiResponse<Void> saveTemplate(@RequestBody PmTemplate template) {
        pmService.saveTemplate(template);
        return ApiResponse.success("保存成功", null);
    }

    @PostMapping("/plans")
    @OperationLog(module = "保养计划", type = "新增")
    public ApiResponse<Void> savePlan(@RequestBody PmPlan plan) {
        pmService.savePlan(plan);
        return ApiResponse.success("保存成功", null);
    }

    @PutMapping("/tasks/{id}/execute")
    @OperationLog(module = "保养任务", type = "执行")
    public ApiResponse<Void> execute(@PathVariable Long id, @RequestBody PmTask task) {
        pmService.executeTask(id, task);
        return ApiResponse.success("执行成功", null);
    }

    @PostMapping("/tasks/generate")
    @OperationLog(module = "保养任务", type = "手动生成")
    public ApiResponse<Void> generate() {
        pmService.generateTasksIfDue();
        return ApiResponse.success("生成完成", null);
    }
}
