package com.manufacture.ops.modules.ai.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class AiSummaryRequest {
    private String deviceName;
    private String faultDesc;
    private String rootCause;
    private String solution;
    private BigDecimal workHours;
}
