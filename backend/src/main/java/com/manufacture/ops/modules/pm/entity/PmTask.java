package com.manufacture.ops.modules.pm.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.manufacture.ops.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pm_task")
public class PmTask extends BaseEntity {
    private Long id;
    private String taskNo;
    private Long planId;
    private Long templateId;
    private Long deviceId;
    private String deviceName;
    private LocalDateTime scheduledTime;
    private String status;
    private Long executorId;
    private String executorName;
    private LocalDateTime executeTime;
    private String summary;
}
