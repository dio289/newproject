package com.manufacture.ops.modules.pm.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.manufacture.ops.modules.pm.entity.PmPlan;
import com.manufacture.ops.modules.pm.entity.PmRecord;
import com.manufacture.ops.modules.pm.entity.PmTask;
import com.manufacture.ops.modules.pm.entity.PmTemplate;
import com.manufacture.ops.modules.pm.mapper.PmPlanMapper;
import com.manufacture.ops.modules.pm.mapper.PmRecordMapper;
import com.manufacture.ops.modules.pm.mapper.PmTaskMapper;
import com.manufacture.ops.modules.pm.mapper.PmTemplateMapper;
import com.manufacture.ops.modules.pm.service.PmService;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PmServiceImpl implements PmService {

    private final PmTemplateMapper templateMapper;
    private final PmPlanMapper planMapper;
    private final PmTaskMapper taskMapper;
    private final PmRecordMapper recordMapper;

    @Override
    public List<PmTemplate> listTemplates() {
        return templateMapper.selectList(new LambdaQueryWrapper<PmTemplate>().eq(PmTemplate::getStatus, 1).orderByDesc(PmTemplate::getId));
    }

    @Override
    public List<PmPlan> listPlans() {
        return planMapper.selectList(new LambdaQueryWrapper<PmPlan>().eq(PmPlan::getStatus, 1).orderByDesc(PmPlan::getId));
    }

    @Override
    public Page<PmTask> pageTasks(long current, long size, String keyword, String status) {
        LambdaQueryWrapper<PmTask> wrapper = new LambdaQueryWrapper<PmTask>()
                .and(StringUtils.isNotBlank(keyword), w -> w.like(PmTask::getTaskNo, keyword).or().like(PmTask::getDeviceName, keyword))
                .eq(StringUtils.isNotBlank(status), PmTask::getStatus, status)
                .orderByDesc(PmTask::getId);
        Page<PmTask> page = new Page<>(current, size);
        taskMapper.selectPage(page, wrapper);
        return page;
    }

    @Override
    public Map<String, Object> getTaskDetail(Long taskId) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("task", taskMapper.selectById(taskId));
        map.put("records", recordMapper.selectList(new LambdaQueryWrapper<PmRecord>().eq(PmRecord::getTaskId, taskId)));
        return map;
    }

    @Override
    public void saveTemplate(PmTemplate template) {
        templateMapper.insert(template);
    }

    @Override
    public void savePlan(PmPlan plan) {
        planMapper.insert(plan);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void executeTask(Long taskId, PmTask task) {
        PmTask dbTask = taskMapper.selectById(taskId);
        dbTask.setStatus("DONE");
        dbTask.setExecuteTime(LocalDateTime.now());
        dbTask.setExecutorId(task.getExecutorId());
        dbTask.setExecutorName(task.getExecutorName());
        dbTask.setSummary(task.getSummary());
        taskMapper.updateById(dbTask);

        PmRecord record = new PmRecord();
        record.setTaskId(taskId);
        record.setItemName("执行总结");
        record.setResult("PASS");
        record.setNote(task.getSummary());
        record.setRecordTime(LocalDateTime.now());
        recordMapper.insert(record);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void generateTasksIfDue() {
        List<PmPlan> plans = planMapper.selectList(new LambdaQueryWrapper<PmPlan>()
                .eq(PmPlan::getStatus, 1)
                .le(PmPlan::getNextGenerateTime, LocalDateTime.now()));
        for (PmPlan plan : plans) {
            PmTask task = new PmTask();
            task.setTaskNo("BY" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) + plan.getId());
            task.setPlanId(plan.getId());
            task.setTemplateId(plan.getTemplateId());
            task.setDeviceId(plan.getDeviceId());
            task.setDeviceName(plan.getDeviceName());
            task.setScheduledTime(plan.getNextGenerateTime());
            task.setStatus("PENDING");
            taskMapper.insert(task);
            plan.setLastGenerateTime(LocalDateTime.now());
            plan.setNextGenerateTime(nextTime(plan.getNextGenerateTime(), plan.getCycleType(), plan.getCycleValue()));
            planMapper.updateById(plan);
        }
    }

    private LocalDateTime nextTime(LocalDateTime current, String cycleType, Integer cycleValue) {
        int value = cycleValue == null ? 1 : cycleValue;
        if ("WEEKLY".equalsIgnoreCase(cycleType)) {
            return current.plusWeeks(value);
        }
        if ("MONTHLY".equalsIgnoreCase(cycleType)) {
            return current.plusMonths(value);
        }
        return current.plusDays(value);
    }
}
