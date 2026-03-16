package com.manufacture.ops.modules.spare.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.manufacture.ops.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("spare_stock_out")
public class SpareStockOut extends BaseEntity {
    private Long id;
    private Long partId;
    private Integer qty;
    private String outType;
    private Long orderId;
    private String operator;
    private LocalDateTime outTime;
}
