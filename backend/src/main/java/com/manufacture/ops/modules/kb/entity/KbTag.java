package com.manufacture.ops.modules.kb.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.manufacture.ops.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("kb_tag")
public class KbTag extends BaseEntity {
    private Long id;
    private String tagName;
    private String tagColor;
    private Integer status;
}
