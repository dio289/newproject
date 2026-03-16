package com.manufacture.ops.modules.ai.dto;

import lombok.Data;

@Data
public class AiRecommendRequest {
    private String keyword;
    private String symptom;
    private String deviceType;
    private String faultType;
}
