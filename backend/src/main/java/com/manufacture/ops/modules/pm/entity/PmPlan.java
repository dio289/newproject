package com.manufacture.ops.modules.pm.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.manufacture.ops.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pm_plan")
public class PmPlan extends BaseEntity {
    private Long id;
    private String planName;
    private Long templateId;
    private String templateName;
    private Long deviceId;
    private String deviceName;
    private String cycleType;
    private Integer cycleValue;
    private LocalDateTime lastGenerateTime;
    private LocalDateTime nextGenerateTime;
    private Integer status;
}
