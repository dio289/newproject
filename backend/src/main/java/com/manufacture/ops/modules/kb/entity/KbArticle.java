package com.manufacture.ops.modules.kb.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.manufacture.ops.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("kb_article")
public class KbArticle extends BaseEntity {
    private Long id;
    private String title;
    private String category;
    private String content;
    private String tags;
    private Integer viewCount;
    private Integer status;
}
