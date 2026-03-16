package com.manufacture.ops.modules.inspect.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.manufacture.ops.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("inspect_route")
public class InspectRoute extends BaseEntity {
    private Long id;
    private String routeName;
    private String routeCode;
    private String areaName;
    private Integer sort;
    private Integer status;
}
