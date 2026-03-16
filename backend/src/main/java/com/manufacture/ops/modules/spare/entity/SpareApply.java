package com.manufacture.ops.modules.spare.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.manufacture.ops.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("spare_apply")
public class SpareApply extends BaseEntity {
    private Long id;
    private String applyNo;
    private Long partId;
    private String partName;
    private Integer qty;
    private String applicantName;
    private String applyDept;
    private String status;
    private String approveBy;
    private LocalDateTime approveTime;
    private Long orderId;
    private String reason;
}
