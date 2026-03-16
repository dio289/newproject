package com.manufacture.ops.modules.system.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.manufacture.ops.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_role")
public class SysRole extends BaseEntity {
    private Long id;
    private String roleName;
    private String roleCode;
    private String dataScope;
    private Integer status;
    private Integer sort;

    @TableField(exist = false)
    private List<Long> menuIds;
}
