package com.example.redis_view_count_api.nosql.controller;

import com.example.redis_view_count_api.nosql.service.NoSqlViewCountService;
import com.example.redis_view_count_api.nosql.service.NosqlBoardViewCountService;
import com.example.redis_view_count_api.nosql.type.ViewType;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/views/nosql")
@RequiredArgsConstructor
public class NosqlViewCountController {

    private final NosqlBoardViewCountService nosqlBoardViewCountService;

    /*
    * 조회 수 조회
    */
    @GetMapping("/{type}/{id}")
    public ResponseEntity<Long> readView(
            @PathVariable("type") String viewType,
            @PathVariable("id") Long id) {

        NoSqlViewCountService noSqlViewCountService = getViewType(viewType);

        return ResponseEntity.ok(noSqlViewCountService.read(id));
    }

    private NoSqlViewCountService getViewType(String viewType) {

        ViewType type = null;
        try {
            type = ViewType.valueOf(viewType.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("잘못된 조회 대상입니다.");
        }

        switch (type) {
            case BOARD -> {
                return nosqlBoardViewCountService;
            }
        }

        return null;
    }
}
