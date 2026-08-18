package com.example.app.controller;

import java.util.Set;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

final class PageUtil {
    private PageUtil() {}
    static Pageable offset(int offset, int limit, String sortBy, String direction, Set<String> allowedSorts) {
        int safeLimit = limit <= 0 ? 20 : Math.min(limit, 100);
        int page = Math.max(0, offset) / safeLimit;
        String safeSort = allowedSorts.contains(sortBy) ? sortBy : "createdAt";
        Sort.Direction dir = "asc".equalsIgnoreCase(direction) ? Sort.Direction.ASC : Sort.Direction.DESC;
        return PageRequest.of(page, safeLimit, Sort.by(dir, safeSort));
    }
}
