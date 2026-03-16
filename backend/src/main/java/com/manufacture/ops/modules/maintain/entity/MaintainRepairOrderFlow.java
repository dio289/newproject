package com.manufacture.ops.modules.maintain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("maintain_repair_order_flow")
public class MaintainRepairOrderFlow {
    private Long id;
    private Long orderId;
    private String nodeName;
    private String actionName;
    private String operator;
    private String status;
    private String comment;
    private LocalDateTime operateTime;
}
