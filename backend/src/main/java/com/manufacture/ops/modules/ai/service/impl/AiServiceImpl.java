package com.manufacture.ops.modules.ai.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.manufacture.ops.common.security.SecurityUtils;
import com.manufacture.ops.modules.ai.dto.AiRecommendRequest;
import com.manufacture.ops.modules.ai.dto.AiSummaryRequest;
import com.manufacture.ops.modules.ai.entity.AiChatLog;
import com.manufacture.ops.modules.ai.entity.AiRecommendLog;
import com.manufacture.ops.modules.ai.mapper.AiChatLogMapper;
import com.manufacture.ops.modules.ai.mapper.AiRecommendLogMapper;
import com.manufacture.ops.modules.ai.service.AiService;
import com.manufacture.ops.modules.kb.service.KbService;
import com.manufacture.ops.modules.maintain.entity.MaintainRepairOrder;
import com.manufacture.ops.modules.maintain.mapper.MaintainRepairOrderMapper;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AiServiceImpl implements AiService {

    private final MaintainRepairOrderMapper orderMapper;
    private final KbService kbService;
    private final AiChatLogMapper chatLogMapper;
    private final AiRecommendLogMapper recommendLogMapper;

    @Override
    public Map<String, Object> recommendSimilarOrders(AiRecommendRequest request) {
        String keyword = StringUtils.defaultIfBlank(request.getKeyword(), request.getSymptom());
        List<MaintainRepairOrder> orders = orderMapper.selectList(new LambdaQueryWrapper<MaintainRepairOrder>()
                .and(StringUtils.isNotBlank(keyword), w -> w.like(MaintainRepairOrder::getFaultDesc, keyword).or().like(MaintainRepairOrder::getReportTitle, keyword).or().like(MaintainRepairOrder::getFaultTypeName, keyword))
                .last("limit 5"));
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("query", StringUtils.defaultString(keyword));
        result.put("matchedOrders", orders);
        result.put("advice", orders.isEmpty() ? "未命中相似工单，建议先确认设备状态并补充故障现象。" : "已匹配历史相似工单，可优先复用处理方案与备件记录。");
        saveRecommendLog("SIMILAR_ORDER", null, request.toString(), result.toString());
        return result;
    }

    @Override
    public Map<String, Object> recommendSteps(AiRecommendRequest request) {
        StringBuilder builder = new StringBuilder();
        builder.append("1. 先确认设备 [").append(StringUtils.defaultString(request.getDeviceType(), "未知类型")).append("] 的运行状态与报警代码。\n");
        builder.append("2. 针对故障类型 [").append(StringUtils.defaultString(request.getFaultType(), "未指定")).append("] 检查电源、传感器、执行机构与通信链路。\n");
        builder.append("3. 结合现象 [").append(StringUtils.defaultString(request.getSymptom(), "无")).append("] 对照知识库案例，优先排查高频原因。\n");
        builder.append("4. 若需更换备件，先确认库存并记录工时与停机时长。\n");
        Map<String, Object> kbResult = kbService.search(StringUtils.defaultIfBlank(request.getFaultType(), request.getSymptom()));
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("steps", builder.toString());
        result.put("references", kbResult);
        saveRecommendLog("STEP_RECOMMEND", null, request.toString(), result.toString());
        return result;
    }

    @Override
    public Map<String, Object> generateSummary(AiSummaryRequest request) {
        String summary = "设备 " + request.getDeviceName() + " 出现故障现象：" + request.getFaultDesc()
                + "。经排查，根因判断为：" + request.getRootCause()
                + "。本次处理措施为：" + request.getSolution()
                + "，累计工时约 " + request.getWorkHours() + " 小时。建议后续将该案例沉淀到知识库，并纳入预防性保养清单。";
        AiChatLog log = new AiChatLog();
        log.setUserId(SecurityUtils.getCurrentUserId());
        log.setScene("SUMMARY");
        log.setQuestion(request.toString());
        log.setAnswer(summary);
        log.setCreateTime(LocalDateTime.now());
        chatLogMapper.insert(log);
        return Map.of("summary", summary);
    }

    @Override
    public Map<String, Object> searchKnowledge(String keyword) {
        Map<String, Object> result = kbService.search(keyword);
        AiChatLog log = new AiChatLog();
        log.setUserId(SecurityUtils.getCurrentUserId());
        log.setScene("KB_SEARCH");
        log.setQuestion(keyword);
        log.setAnswer(result.toString());
        log.setCreateTime(LocalDateTime.now());
        chatLogMapper.insert(log);
        return result;
    }

    private void saveRecommendLog(String bizType, Long bizId, String requestPayload, String responsePayload) {
        AiRecommendLog log = new AiRecommendLog();
        log.setUserId(SecurityUtils.getCurrentUserId());
        log.setBizType(bizType);
        log.setBizId(bizId);
        log.setRequestPayload(requestPayload);
        log.setResponsePayload(responsePayload);
        log.setCreateTime(LocalDateTime.now());
        recommendLogMapper.insert(log);
    }
}
