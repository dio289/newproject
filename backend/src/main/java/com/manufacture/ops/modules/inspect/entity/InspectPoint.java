package com.manufacture.ops.modules.inspect.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.manufacture.ops.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("inspect_point")
public class InspectPoint extends BaseEntity {
    private Long id;
    private Long routeId;
    private Long deviceId;
    private String deviceName;
    private String pointName;
    private String standardValue;
    private String unit;
    private Integer sort;
    private Integer status;
}
