package com.manufacture.ops.modules.maintain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.manufacture.ops.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("maintain_repair_order")
public class MaintainRepairOrder extends BaseEntity {
    private Long id;
    private String orderNo;
    private String sourceType;
    private Long sourceId;
    private String reportTitle;
    private Long deviceId;
    private String deviceName;
    private String deviceCategoryName;
    private Long faultTypeId;
    private String faultTypeName;
    private String faultDesc;
    private String urgency;
    private String status;
    private Long reporterId;
    private String reporterName;
    private Long assigneeId;
    private String assigneeName;
    private LocalDateTime reportedTime;
    private LocalDateTime dispatchedTime;
    private LocalDateTime responseTime;
    private LocalDateTime finishTime;
    private LocalDateTime acceptTime;
    private Integer evaluateScore;
    private String evaluateComment;
    private BigDecimal workHours;
    private BigDecimal downtimeHours;
    private BigDecimal spareCost;
    private String rootCause;
    private String solution;
    private Integer archived;
}
