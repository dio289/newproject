package com.manufacture.ops.modules.maintain.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.manufacture.ops.modules.maintain.entity.MaintainAcceptance;
import com.manufacture.ops.modules.maintain.entity.MaintainFaultType;
import com.manufacture.ops.modules.maintain.entity.MaintainRepairOrder;
import com.manufacture.ops.modules.maintain.entity.MaintainRepairOrderFlow;

import java.util.List;
import java.util.Map;

public interface MaintainService {
    List<MaintainFaultType> listFaultTypes();

    Page<MaintainRepairOrder> pageOrders(long current, long size, String keyword, String status, Long assigneeId);

    Map<String, Object> getOrderDetail(Long orderId);

    void saveOrder(MaintainRepairOrder order);

    void dispatchOrder(Long orderId, MaintainRepairOrder order);

    void processOrder(Long orderId, MaintainRepairOrder order);

    void acceptOrder(Long orderId, MaintainAcceptance acceptance);

    List<MaintainRepairOrderFlow> listFlows(Long orderId);
}
