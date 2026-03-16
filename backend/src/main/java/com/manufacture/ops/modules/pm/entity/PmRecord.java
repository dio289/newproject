package com.manufacture.ops.modules.pm.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("pm_record")
public class PmRecord {
    private Long id;
    private Long taskId;
    private String itemName;
    private String result;
    private String note;
    private LocalDateTime recordTime;
}
