package com.manufacture.ops.modules.ai.service;

import com.manufacture.ops.modules.ai.dto.AiRecommendRequest;
import com.manufacture.ops.modules.ai.dto.AiSummaryRequest;

import java.util.Map;

public interface AiService {
    Map<String, Object> recommendSimilarOrders(AiRecommendRequest request);

    Map<String, Object> recommendSteps(AiRecommendRequest request);

    Map<String, Object> generateSummary(AiSummaryRequest request);

    Map<String, Object> searchKnowledge(String keyword);
}
