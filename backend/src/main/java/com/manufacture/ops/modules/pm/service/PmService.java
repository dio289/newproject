package com.manufacture.ops.modules.pm.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.manufacture.ops.modules.pm.entity.PmPlan;
import com.manufacture.ops.modules.pm.entity.PmTask;
import com.manufacture.ops.modules.pm.entity.PmTemplate;

import java.util.List;
import java.util.Map;

public interface PmService {
    List<PmTemplate> listTemplates();

    List<PmPlan> listPlans();

    Page<PmTask> pageTasks(long current, long size, String keyword, String status);

    Map<String, Object> getTaskDetail(Long taskId);

    void saveTemplate(PmTemplate template);

    void savePlan(PmPlan plan);

    void executeTask(Long taskId, PmTask task);

    void generateTasksIfDue();
}
