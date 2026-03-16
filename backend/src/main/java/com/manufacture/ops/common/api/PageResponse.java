package com.manufacture.ops.common.api;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class PageResponse<T> {
    private List<T> records;
    private long total;
    private long current;
    private long size;
}
