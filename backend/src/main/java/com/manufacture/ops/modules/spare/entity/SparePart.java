package com.manufacture.ops.modules.spare.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.manufacture.ops.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("spare_part")
public class SparePart extends BaseEntity {
    private Long id;
    private String partNo;
    private String partName;
    private Long categoryId;
    private String categoryName;
    private String model;
    private String unit;
    private Integer safetyStock;
    private String shelfLocation;
    private String supplier;
    private BigDecimal price;
    private Integer status;
}
