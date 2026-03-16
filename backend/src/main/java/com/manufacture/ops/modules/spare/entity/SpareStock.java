package com.manufacture.ops.modules.spare.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("spare_stock")
public class SpareStock {
    private Long id;
    private Long partId;
    private Integer currentQty;
    private Integer frozenQty;
    private Integer availableQty;
    private Integer warningFlag;
    private LocalDateTime lastInTime;
    private LocalDateTime lastOutTime;
}
