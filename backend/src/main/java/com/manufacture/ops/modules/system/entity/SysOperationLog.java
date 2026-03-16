package com.manufacture.ops.modules.system.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("sys_log_operation")
public class SysOperationLog {
    private Long id;
    private String module;
    private String operationType;
    private String operator;
    private String requestUri;
    private String requestMethod;
    private Integer costMillis;
    private Integer status;
    private String errorMessage;
    private LocalDateTime operateTime;
}
