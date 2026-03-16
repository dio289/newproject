package com.manufacture.ops.modules.asset.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.manufacture.ops.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("asset_device_category")
public class AssetDeviceCategory extends BaseEntity {
    private Long id;
    private Long parentId;
    private String categoryName;
    private String categoryCode;
    private Integer sort;
    private Integer status;
}
