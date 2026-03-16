package com.manufacture.ops.modules.pm.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.manufacture.ops.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pm_template")
public class PmTemplate extends BaseEntity {
    private Long id;
    private String templateName;
    private Long deviceCategoryId;
    private String deviceCategoryName;
    private String itemsJson;
    private Integer standardDuration;
    private Integer status;
}
