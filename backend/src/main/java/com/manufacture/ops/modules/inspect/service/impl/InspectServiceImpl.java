package com.manufacture.ops.modules.inspect.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.manufacture.ops.modules.inspect.entity.InspectException;
import com.manufacture.ops.modules.inspect.entity.InspectPlan;
import com.manufacture.ops.modules.inspect.entity.InspectPoint;
import com.manufacture.ops.modules.inspect.entity.InspectRecord;
import com.manufacture.ops.modules.inspect.entity.InspectRoute;
import com.manufacture.ops.modules.inspect.entity.InspectTask;
import com.manufacture.ops.modules.inspect.mapper.InspectExceptionMapper;
import com.manufacture.ops.modules.inspect.mapper.InspectPlanMapper;
import com.manufacture.ops.modules.inspect.mapper.InspectPointMapper;
import com.manufacture.ops.modules.inspect.mapper.InspectRecordMapper;
import com.manufacture.ops.modules.inspect.mapper.InspectRouteMapper;
import com.manufacture.ops.modules.inspect.mapper.InspectTaskMapper;
import com.manufacture.ops.modules.inspect.service.InspectService;
import com.manufacture.ops.modules.maintain.entity.MaintainRepairOrder;
import com.manufacture.ops.modules.maintain.service.MaintainService;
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
public class InspectServiceImpl implements InspectService {

    private final InspectRouteMapper routeMapper;
    private final InspectPointMapper pointMapper;
    private final InspectPlanMapper planMapper;
    private final InspectTaskMapper taskMapper;
    private final InspectRecordMapper recordMapper;
    private final InspectExceptionMapper exceptionMapper;
    private final MaintainService maintainService;

    @Override
    public List<InspectRoute> listRoutes() {
        return routeMapper.selectList(new LambdaQueryWrapper<InspectRoute>().eq(InspectRoute::getStatus, 1).orderByAsc(InspectRoute::getSort));
    }

    @Override
    public List<InspectPoint> listPoints(Long routeId) {
        return pointMapper.selectList(new LambdaQueryWrapper<InspectPoint>().eq(routeId != null, InspectPoint::getRouteId, routeId).orderByAsc(InspectPoint::getSort));
    }

    @Override
    public List<InspectPlan> listPlans() {
        return planMapper.selectList(new LambdaQueryWrapper<InspectPlan>().eq(InspectPlan::getStatus, 1).orderByDesc(InspectPlan::getId));
    }

    @Override
    public Page<InspectTask> pageTasks(long current, long size, String keyword, String status) {
        LambdaQueryWrapper<InspectTask> wrapper = new LambdaQueryWrapper<InspectTask>()
                .and(StringUtils.isNotBlank(keyword), w -> w.like(InspectTask::getTaskNo, keyword).or().like(InspectTask::getRouteName, keyword))
                .eq(StringUtils.isNotBlank(status), InspectTask::getStatus, status)
                .orderByDesc(InspectTask::getId);
        Page<InspectTask> page = new Page<>(current, size);
        taskMapper.selectPage(page, wrapper);
        return page;
    }

    @Override
    public Map<String, Object> getTaskDetail(Long taskId) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("task", taskMapper.selectById(taskId));
        map.put("records", recordMapper.selectList(new LambdaQueryWrapper<InspectRecord>().eq(InspectRecord::getTaskId, taskId)));
        map.put("exceptions", exceptionMapper.selectList(new LambdaQueryWrapper<InspectException>().eq(InspectException::getTaskId, taskId)));
        return map;
    }

    @Override
    public void saveTask(InspectTask task) {
        task.setTaskNo("XJ" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")));
        task.setTaskDate(LocalDateTime.now());
        task.setStatus("PENDING");
        task.setAbnormalCount(0);
        taskMapper.insert(task);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveRecord(InspectRecord record) {
        record.setRecordTime(LocalDateTime.now());
        recordMapper.insert(record);
        InspectTask task = taskMapper.selectById(record.getTaskId());
        if (task != null && task.getStartTime() == null) {
            task.setStartTime(LocalDateTime.now());
            task.setStatus("RUNNING");
            taskMapper.updateById(task);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveException(InspectException exceptionInfo) {
        exceptionInfo.setReportTime(LocalDateTime.now());
        exceptionInfo.setStatus("OPEN");
        exceptionMapper.insert(exceptionInfo);
        InspectTask task = taskMapper.selectById(exceptionInfo.getTaskId());
        if (task != null) {
            task.setAbnormalCount((task.getAbnormalCount() == null ? 0 : task.getAbnormalCount()) + 1);
            task.setStatus("ABNORMAL");
            taskMapper.updateById(task);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void transferExceptionToOrder(Long exceptionId) {
        InspectException exceptionInfo = exceptionMapper.selectById(exceptionId);
        MaintainRepairOrder order = new MaintainRepairOrder();
        order.setSourceType("INSPECT");
        order.setSourceId(exceptionInfo.getId());
        order.setReportTitle("巡检异常转维修工单");
        order.setDeviceId(exceptionInfo.getDeviceId());
        order.setFaultDesc(exceptionInfo.getDescription());
        order.setUrgency("HIGH");
        order.setReporterName("巡检系统");
        maintainService.saveOrder(order);
        Page<MaintainRepairOrder> page = maintainService.pageOrders(1, 1, null, null, null);
        Long orderId = page.getRecords().isEmpty() ? null : page.getRecords().get(0).getId();
        exceptionInfo.setStatus("TRANSFERRED");
        exceptionInfo.setTransferOrderId(orderId);
        exceptionMapper.updateById(exceptionInfo);
    }
}
