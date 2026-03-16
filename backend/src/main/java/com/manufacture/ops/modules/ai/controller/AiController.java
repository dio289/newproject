package com.manufacture.ops.modules.ai.controller;

import com.manufacture.ops.common.api.ApiResponse;
import com.manufacture.ops.modules.ai.dto.AiRecommendRequest;
import com.manufacture.ops.modules.ai.dto.AiSummaryRequest;
import com.manufacture.ops.modules.ai.service.AiService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AiController {

    private final AiService aiService;

    @PostMapping("/similar-orders")
    public ApiResponse<Map<String, Object>> similarOrders(@RequestBody AiRecommendRequest request) {
        return ApiResponse.success(aiService.recommendSimilarOrders(request));
    }

    @PostMapping("/steps")
    public ApiResponse<Map<String, Object>> steps(@RequestBody AiRecommendRequest request) {
        return ApiResponse.success(aiService.recommendSteps(request));
    }

    @PostMapping("/summary")
    public ApiResponse<Map<String, Object>> summary(@RequestBody AiSummaryRequest request) {
        return ApiResponse.success(aiService.generateSummary(request));
    }

    @GetMapping("/kb-search")
    public ApiResponse<Map<String, Object>> kbSearch(@RequestParam String keyword) {
        return ApiResponse.success(aiService.searchKnowledge(keyword));
    }
}
