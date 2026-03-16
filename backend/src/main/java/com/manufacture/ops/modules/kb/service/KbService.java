package com.manufacture.ops.modules.kb.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.manufacture.ops.modules.kb.entity.KbArticle;
import com.manufacture.ops.modules.kb.entity.KbFaultCase;
import com.manufacture.ops.modules.kb.entity.KbTag;

import java.util.List;
import java.util.Map;

public interface KbService {
    List<KbTag> listTags();

    Page<KbArticle> pageArticles(long current, long size, String keyword);

    Page<KbFaultCase> pageCases(long current, long size, String keyword);

    void saveArticle(KbArticle article);

    void saveCase(KbFaultCase faultCase);

    Map<String, Object> search(String keyword);
}
