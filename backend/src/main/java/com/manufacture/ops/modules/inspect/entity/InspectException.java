package com.manufacture.ops.modules.inspect.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("inspect_exception")
public class InspectException {
    private Long id;
    private Long taskId;
    private Long recordId;
    private Long deviceId;
    private String title;
    private String description;
    private String severity;
    private String status;
    private Long transferOrderId;
    private LocalDateTime reportTime;
}
