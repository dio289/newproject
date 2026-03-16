package com.manufacture.ops.modules.kb.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.manufacture.ops.common.api.ApiResponse;
import com.manufacture.ops.common.api.PageResponse;
import com.manufacture.ops.common.logging.OperationLog;
import com.manufacture.ops.modules.kb.entity.KbArticle;
import com.manufacture.ops.modules.kb.entity.KbFaultCase;
import com.manufacture.ops.modules.kb.entity.KbTag;
import com.manufacture.ops.modules.kb.service.KbService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/kb")
@RequiredArgsConstructor
public class KbController {

    private final KbService kbService;

    @GetMapping("/tags")
    public ApiResponse<List<KbTag>> tags() {
        return ApiResponse.success(kbService.listTags());
    }

    @GetMapping("/articles")
    public ApiResponse<PageResponse<KbArticle>> articles(@RequestParam(defaultValue = "1") long current,
                                                         @RequestParam(defaultValue = "10") long size,
                                                         @RequestParam(required = false) String keyword) {
        Page<KbArticle> page = kbService.pageArticles(current, size, keyword);
        return ApiResponse.success(PageResponse.<KbArticle>builder()
                .records(page.getRecords())
                .total(page.getTotal())
                .current(page.getCurrent())
                .size(page.getSize())
                .build());
    }

    @GetMapping("/cases")
    public ApiResponse<PageResponse<KbFaultCase>> cases(@RequestParam(defaultValue = "1") long current,
                                                        @RequestParam(defaultValue = "10") long size,
                                                        @RequestParam(required = false) String keyword) {
        Page<KbFaultCase> page = kbService.pageCases(current, size, keyword);
        return ApiResponse.success(PageResponse.<KbFaultCase>builder()
                .records(page.getRecords())
                .total(page.getTotal())
                .current(page.getCurrent())
                .size(page.getSize())
                .build());
    }

    @PostMapping("/articles")
    @OperationLog(module = "知识库", type = "新增文章")
    public ApiResponse<Void> saveArticle(@RequestBody KbArticle article) {
        kbService.saveArticle(article);
        return ApiResponse.success("保存成功", null);
    }

    @PostMapping("/cases")
    @OperationLog(module = "知识库", type = "新增案例")
    public ApiResponse<Void> saveCase(@RequestBody KbFaultCase faultCase) {
        kbService.saveCase(faultCase);
        return ApiResponse.success("保存成功", null);
    }

    @GetMapping("/search")
    public ApiResponse<Map<String, Object>> search(@RequestParam String keyword) {
        return ApiResponse.success(kbService.search(keyword));
    }
}
