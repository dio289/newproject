package com.manufacture.ops.modules.ai.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("ai_recommend_log")
public class AiRecommendLog {
    private Long id;
    private Long userId;
    private String bizType;
    private Long bizId;
    private String requestPayload;
    private String responsePayload;
    private LocalDateTime createTime;
}
