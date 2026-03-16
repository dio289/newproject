package com.manufacture.ops.modules.maintain.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.manufacture.ops.common.security.SecurityUtils;
import com.manufacture.ops.modules.maintain.entity.MaintainAcceptance;
import com.manufacture.ops.modules.maintain.entity.MaintainFaultType;
import com.manufacture.ops.modules.maintain.entity.MaintainRepairOrder;
import com.manufacture.ops.modules.maintain.entity.MaintainRepairOrderFlow;
import com.manufacture.ops.modules.maintain.mapper.MaintainAcceptanceMapper;
import com.manufacture.ops.modules.maintain.mapper.MaintainFaultTypeMapper;
import com.manufacture.ops.modules.maintain.mapper.MaintainRepairOrderFlowMapper;
import com.manufacture.ops.modules.maintain.mapper.MaintainRepairOrderMapper;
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
public class MaintainServiceImpl implements MaintainService {

    private final MaintainFaultTypeMapper faultTypeMapper;
    private final MaintainRepairOrderMapper orderMapper;
    private final MaintainRepairOrderFlowMapper flowMapper;
    private final MaintainAcceptanceMapper acceptanceMapper;

    @Override
    public List<MaintainFaultType> listFaultTypes() {
        return faultTypeMapper.selectList(new LambdaQueryWrapper<MaintainFaultType>().eq(MaintainFaultType::getStatus, 1).orderByAsc(MaintainFaultType::getSort));
    }

    @Override
    public Page<MaintainRepairOrder> pageOrders(long current, long size, String keyword, String status, Long assigneeId) {
        LambdaQueryWrapper<MaintainRepairOrder> wrapper = new LambdaQueryWrapper<MaintainRepairOrder>()
                .and(StringUtils.isNotBlank(keyword), w -> w.like(MaintainRepairOrder::getOrderNo, keyword).or().like(MaintainRepairOrder::getReportTitle, keyword).or().like(MaintainRepairOrder::getDeviceName, keyword))
                .eq(StringUtils.isNotBlank(status), MaintainRepairOrder::getStatus, status)
                .eq(assigneeId != null, MaintainRepairOrder::getAssigneeId, assigneeId)
                .orderByDesc(MaintainRepairOrder::getId);
        Page<MaintainRepairOrder> page = new Page<>(current, size);
        orderMapper.selectPage(page, wrapper);
        return page;
    }

    @Override
    public Map<String, Object> getOrderDetail(Long orderId) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("order", orderMapper.selectById(orderId));
        map.put("flows", listFlows(orderId));
        map.put("acceptance", acceptanceMapper.selectOne(new LambdaQueryWrapper<MaintainAcceptance>().eq(MaintainAcceptance::getOrderId, orderId)));
        return map;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveOrder(MaintainRepairOrder order) {
        order.setOrderNo("WX" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")));
        order.setStatus("REPORTED");
        order.setReportedTime(LocalDateTime.now());
        order.setArchived(0);
        orderMapper.insert(order);
        insertFlow(order.getId(), "报修", "工单创建", "REPORTED", order.getFaultDesc());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void dispatchOrder(Long orderId, MaintainRepairOrder order) {
        MaintainRepairOrder dbOrder = orderMapper.selectById(orderId);
        dbOrder.setAssigneeId(order.getAssigneeId());
        dbOrder.setAssigneeName(order.getAssigneeName());
        dbOrder.setStatus("DISPATCHED");
        dbOrder.setDispatchedTime(LocalDateTime.now());
        orderMapper.updateById(dbOrder);
        insertFlow(orderId, "派单", "分派工程师", "DISPATCHED", "已分派给 " + order.getAssigneeName());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void processOrder(Long orderId, MaintainRepairOrder order) {
        MaintainRepairOrder dbOrder = orderMapper.selectById(orderId);
        dbOrder.setStatus("COMPLETED");
        if (dbOrder.getResponseTime() == null) {
            dbOrder.setResponseTime(LocalDateTime.now());
        }
        dbOrder.setFinishTime(LocalDateTime.now());
        dbOrder.setWorkHours(order.getWorkHours());
        dbOrder.setDowntimeHours(order.getDowntimeHours());
        dbOrder.setSpareCost(order.getSpareCost());
        dbOrder.setRootCause(order.getRootCause());
        dbOrder.setSolution(order.getSolution());
        orderMapper.updateById(dbOrder);
        insertFlow(orderId, "处理", "维修完成", "COMPLETED", order.getSolution());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void acceptOrder(Long orderId, MaintainAcceptance acceptance) {
        MaintainRepairOrder dbOrder = orderMapper.selectById(orderId);
        dbOrder.setStatus("ACCEPTED");
        dbOrder.setAcceptTime(LocalDateTime.now());
        dbOrder.setEvaluateScore(acceptance.getScore());
        dbOrder.setEvaluateComment(acceptance.getComment());
        dbOrder.setArchived(1);
        orderMapper.updateById(dbOrder);
        acceptance.setOrderId(orderId);
        acceptance.setAcceptTime(LocalDateTime.now());
        acceptance.setAcceptBy(SecurityUtils.getCurrentUsername("system"));
        acceptanceMapper.insert(acceptance);
        insertFlow(orderId, "验收", "工单验收", "ACCEPTED", acceptance.getComment());
    }

    @Override
    public List<MaintainRepairOrderFlow> listFlows(Long orderId) {
        return flowMapper.selectList(new LambdaQueryWrapper<MaintainRepairOrderFlow>().eq(MaintainRepairOrderFlow::getOrderId, orderId).orderByAsc(MaintainRepairOrderFlow::getOperateTime));
    }

    private void insertFlow(Long orderId, String nodeName, String actionName, String status, String comment) {
        MaintainRepairOrderFlow flow = new MaintainRepairOrderFlow();
        flow.setOrderId(orderId);
        flow.setNodeName(nodeName);
        flow.setActionName(actionName);
        flow.setStatus(status);
        flow.setComment(comment);
        flow.setOperator(SecurityUtils.getCurrentUsername("system"));
        flow.setOperateTime(LocalDateTime.now());
        flowMapper.insert(flow);
    }
}
