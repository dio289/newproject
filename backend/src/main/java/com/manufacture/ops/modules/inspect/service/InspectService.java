package com.manufacture.ops.modules.inspect.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.manufacture.ops.modules.inspect.entity.InspectException;
import com.manufacture.ops.modules.inspect.entity.InspectPlan;
import com.manufacture.ops.modules.inspect.entity.InspectPoint;
import com.manufacture.ops.modules.inspect.entity.InspectRecord;
import com.manufacture.ops.modules.inspect.entity.InspectRoute;
import com.manufacture.ops.modules.inspect.entity.InspectTask;

import java.util.List;
import java.util.Map;

public interface InspectService {
    List<InspectRoute> listRoutes();

    List<InspectPoint> listPoints(Long routeId);

    List<InspectPlan> listPlans();

    Page<InspectTask> pageTasks(long current, long size, String keyword, String status);

    Map<String, Object> getTaskDetail(Long taskId);

    void saveTask(InspectTask task);

    void saveRecord(InspectRecord record);

    void saveException(InspectException exceptionInfo);

    void transferExceptionToOrder(Long exceptionId);
}
