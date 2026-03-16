package com.manufacture.ops.modules.maintain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("maintain_acceptance")
public class MaintainAcceptance {
    private Long id;
    private Long orderId;
    private String result;
    private Integer score;
    private String comment;
    private String acceptBy;
    private LocalDateTime acceptTime;
}
