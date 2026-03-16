package com.manufacture.ops.modules.kb.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.manufacture.ops.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("kb_fault_case")
public class KbFaultCase extends BaseEntity {
    private Long id;
    private String caseTitle;
    private String deviceType;
    private String faultSymptom;
    private String causeAnalysis;
    private String solution;
    private String tags;
    private Integer status;
}
