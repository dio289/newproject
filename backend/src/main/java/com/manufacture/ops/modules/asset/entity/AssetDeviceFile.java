package com.manufacture.ops.modules.asset.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("asset_device_file")
public class AssetDeviceFile {
    private Long id;
    private Long deviceId;
    private String fileName;
    private String fileUrl;
    private String fileType;
    private Long fileSize;
}
