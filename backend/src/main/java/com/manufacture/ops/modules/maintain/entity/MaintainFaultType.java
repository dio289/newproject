package com.manufacture.ops.modules.maintain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.manufacture.ops.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("maintain_fault_type")
public class MaintainFaultType extends BaseEntity {
    private Long id;
    private String faultTypeName;
    private String faultCode;
    private Integer status;
    private Integer sort;
}
