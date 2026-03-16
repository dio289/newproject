package com.manufacture.ops.modules.inspect.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("inspect_record")
public class InspectRecord {
    private Long id;
    private Long taskId;
    private Long pointId;
    private String pointName;
    private String result;
    private String actualValue;
    private Integer abnormal;
    private String description;
    private String photoUrl;
    private LocalDateTime recordTime;
}
