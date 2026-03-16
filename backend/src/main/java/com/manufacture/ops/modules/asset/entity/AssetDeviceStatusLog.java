package com.manufacture.ops.modules.asset.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("asset_device_status_log")
public class AssetDeviceStatusLog {
    private Long id;
    private Long deviceId;
    private String fromStatus;
    private String toStatus;
    private String reason;
    private String operator;
    private LocalDateTime occurTime;
}
