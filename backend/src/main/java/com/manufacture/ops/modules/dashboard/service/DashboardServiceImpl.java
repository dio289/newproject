package com.manufacture.ops.modules.dashboard.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.manufacture.ops.modules.asset.entity.AssetDevice;
import com.manufacture.ops.modules.asset.mapper.AssetDeviceMapper;
import com.manufacture.ops.modules.inspect.entity.InspectTask;
import com.manufacture.ops.modules.inspect.mapper.InspectTaskMapper;
import com.manufacture.ops.modules.maintain.entity.MaintainRepairOrder;
import com.manufacture.ops.modules.maintain.mapper.MaintainRepairOrderMapper;
import com.manufacture.ops.modules.pm.entity.PmTask;
import com.manufacture.ops.modules.pm.mapper.PmTaskMapper;
import com.manufacture.ops.modules.spare.entity.SpareApply;
import com.manufacture.ops.modules.spare.mapper.SpareApplyMapper;
import com.manufacture.ops.modules.spare.service.SpareService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final AssetDeviceMapper deviceMapper;
    private final MaintainRepairOrderMapper orderMapper;
    private final InspectTaskMapper inspectTaskMapper;
    private final PmTaskMapper pmTaskMapper;
    private final SpareApplyMapper spareApplyMapper;
    private final SpareService spareService;
    private final StringRedisTemplate redisTemplate;

    @Override
    public Map<String, Object> getOverview() {
        long deviceTotal = deviceMapper.selectCount(new LambdaQueryWrapper<AssetDevice>().eq(AssetDevice::getDeleted, 0));
        long orderTotal = orderMapper.selectCount(null);
        long openOrderCount = orderMapper.selectCount(new LambdaQueryWrapper<MaintainRepairOrder>().notIn(MaintainRepairOrder::getStatus, List.of("ACCEPTED")));
        long inspectDone = inspectTaskMapper.selectCount(new LambdaQueryWrapper<InspectTask>().eq(InspectTask::getStatus, "DONE"));
        long inspectTotal = inspectTaskMapper.selectCount(null);
        long pmDone = pmTaskMapper.selectCount(new LambdaQueryWrapper<PmTask>().eq(PmTask::getStatus, "DONE"));
        long pmTotal = pmTaskMapper.selectCount(null);
        long sparePending = spareApplyMapper.selectCount(new LambdaQueryWrapper<SpareApply>().eq(SpareApply::getStatus, "PENDING"));

        List<Map<String, Object>> faultTypeDist = orderMapper.selectList(new LambdaQueryWrapper<MaintainRepairOrder>().last("limit 8")).stream()
                .map(item -> Map.<String, Object>of("name", item.getFaultTypeName() == null ? "Uncategorized" : item.getFaultTypeName(), "value", 1))
                .collect(Collectors.toList());
        List<Map<String, Object>> workOrders = orderMapper.selectList(new LambdaQueryWrapper<MaintainRepairOrder>().last("limit 6")).stream()
                .map(item -> Map.<String, Object>of("label", item.getOrderNo(), "value", item.getWorkHours() == null ? 0 : item.getWorkHours()))
                .collect(Collectors.toList());
        Map<String, Object> result = Map.of(
                "cards", Map.of(
                        "deviceTotal", deviceTotal,
                        "orderTotal", orderTotal,
                        "openOrderCount", openOrderCount,
                        "sparePending", sparePending,
                        "inspectRate", inspectTotal == 0 ? 0 : Math.round((double) inspectDone * 100 / inspectTotal),
                        "pmRate", pmTotal == 0 ? 0 : Math.round((double) pmDone * 100 / pmTotal)
                ),
                "charts", Map.of(
                        "faultTypeDist", faultTypeDist,
                        "workOrders", workOrders,
                        "stockWarnings", spareService.stockWarnings()
                )
        );
        try {
            redisTemplate.opsForValue().set("dashboard:last-refresh", LocalDateTime.now().toString(), Duration.ofMinutes(10));
        } catch (Exception ignored) {
        }
        return result;
    }
}