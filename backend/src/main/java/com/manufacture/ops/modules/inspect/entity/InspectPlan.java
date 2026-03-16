package com.manufacture.ops.modules.inspect.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.manufacture.ops.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("inspect_plan")
public class InspectPlan extends BaseEntity {
    private Long id;
    private String planName;
    private Long routeId;
    private String routeName;
    private String cycleType;
    private Integer cycleValue;
    private Long inspectorId;
    private String inspectorName;
    private LocalDateTime nextExecuteTime;
    private Integer status;
}
