package com.manufacture.ops.modules.ai.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("ai_chat_log")
public class AiChatLog {
    private Long id;
    private Long userId;
    private String scene;
    private String question;
    private String answer;
    private LocalDateTime createTime;
}
