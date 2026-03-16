package com.manufacture.ops.modules.asset.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.manufacture.ops.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("asset_device")
public class AssetDevice extends BaseEntity {
    private Long id;
    private String assetNo;
    private String deviceName;
    private Long categoryId;
    private String categoryName;
    private String model;
    private String specification;
    private String manufacturer;
    private String serialNumber;
    private String location;
    private String status;
    private String lifecycleStage;
    private Long ownerDeptId;
    private String responsiblePerson;
    private LocalDate installDate;
    private LocalDate warrantyDate;
    private LocalDate nextMaintainDate;
    private BigDecimal assetValue;
    private Integer runningHours;
    private Integer deleted;
}
