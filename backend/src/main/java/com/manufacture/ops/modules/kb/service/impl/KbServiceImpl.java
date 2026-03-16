package com.manufacture.ops.modules.kb.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.manufacture.ops.modules.kb.entity.KbArticle;
import com.manufacture.ops.modules.kb.entity.KbFaultCase;
import com.manufacture.ops.modules.kb.entity.KbTag;
import com.manufacture.ops.modules.kb.mapper.KbArticleMapper;
import com.manufacture.ops.modules.kb.mapper.KbFaultCaseMapper;
import com.manufacture.ops.modules.kb.mapper.KbTagMapper;
import com.manufacture.ops.modules.kb.service.KbService;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class KbServiceImpl implements KbService {

    private final KbTagMapper tagMapper;
    private final KbArticleMapper articleMapper;
    private final KbFaultCaseMapper caseMapper;

    @Override
    public List<KbTag> listTags() {
        return tagMapper.selectList(new LambdaQueryWrapper<KbTag>().eq(KbTag::getStatus, 1).orderByDesc(KbTag::getId));
    }

    @Override
    public Page<KbArticle> pageArticles(long current, long size, String keyword) {
        Page<KbArticle> page = new Page<>(current, size);
        articleMapper.selectPage(page, new LambdaQueryWrapper<KbArticle>()
                .and(StringUtils.isNotBlank(keyword), w -> w.like(KbArticle::getTitle, keyword).or().like(KbArticle::getContent, keyword))
                .orderByDesc(KbArticle::getId));
        return page;
    }

    @Override
    public Page<KbFaultCase> pageCases(long current, long size, String keyword) {
        Page<KbFaultCase> page = new Page<>(current, size);
        caseMapper.selectPage(page, new LambdaQueryWrapper<KbFaultCase>()
                .and(StringUtils.isNotBlank(keyword), w -> w.like(KbFaultCase::getCaseTitle, keyword).or().like(KbFaultCase::getFaultSymptom, keyword))
                .orderByDesc(KbFaultCase::getId));
        return page;
    }

    @Override
    public void saveArticle(KbArticle article) {
        articleMapper.insert(article);
    }

    @Override
    public void saveCase(KbFaultCase faultCase) {
        caseMapper.insert(faultCase);
    }

    @Override
    public Map<String, Object> search(String keyword) {
        List<KbArticle> articles = articleMapper.selectList(new LambdaQueryWrapper<KbArticle>()
                .and(StringUtils.isNotBlank(keyword), w -> w.like(KbArticle::getTitle, keyword).or().like(KbArticle::getContent, keyword))
                .last("limit 5"));
        List<KbFaultCase> cases = caseMapper.selectList(new LambdaQueryWrapper<KbFaultCase>()
                .and(StringUtils.isNotBlank(keyword), w -> w.like(KbFaultCase::getCaseTitle, keyword).or().like(KbFaultCase::getFaultSymptom, keyword))
                .last("limit 5"));
        return Map.of("articles", articles, "cases", cases);
    }
}
