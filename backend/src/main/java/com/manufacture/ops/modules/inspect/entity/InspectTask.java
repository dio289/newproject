package com.manufacture.ops.modules.inspect.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.manufacture.ops.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("inspect_task")
public class InspectTask extends BaseEntity {
    private Long id;
    private String taskNo;
    private Long planId;
    private Long routeId;
    private String routeName;
    private LocalDateTime taskDate;
    private Long inspectorId;
    private String inspectorName;
    private String status;
    private LocalDateTime startTime;
    private LocalDateTime finishTime;
    private Integer abnormalCount;
}
