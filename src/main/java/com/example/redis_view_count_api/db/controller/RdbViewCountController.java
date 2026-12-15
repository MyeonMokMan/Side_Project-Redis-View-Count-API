package com.example.redis_view_count_api.db.controller;

import com.example.redis_view_count_api.db.service.RdbBoardViewCountService;
import com.example.redis_view_count_api.db.service.RdbViewCountService;
import com.example.redis_view_count_api.nosql.service.NoSqlViewCountService;
import com.example.redis_view_count_api.nosql.service.NosqlBoardViewCountService;
import com.example.redis_view_count_api.nosql.type.ViewType;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/views/rdb")
@RequiredArgsConstructor
public class RdbViewCountController {

    private final RdbBoardViewCountService rdbBoardViewCountService;

    /*
     * 조회 수 조회
     */
    @GetMapping("/{type}/{id}")
    public ResponseEntity<Long> readView(
            @PathVariable("type") String viewType,
            @PathVariable("id") Long id) {

        RdbViewCountService noSqlViewCountService = getViewType(viewType);

        return ResponseEntity.ok(noSqlViewCountService.read(id));
    }

    /*
     * 조회 수 증가
     */
    @PostMapping("/{type}/{id}/users/{userId}")
    public Long increaseView(
            @PathVariable("type") String viewType,
            @PathVariable("id") Long id,
            @PathVariable("userId") Long userId
    ) {

        RdbViewCountService rdbViewCountService = getViewType(viewType);

        return rdbViewCountService.increase(id, userId);
    }

    /*
     * 조회 수 타입
     */
    private RdbViewCountService getViewType(String viewType) {

        ViewType type = null;
        try {
            type = ViewType.valueOf(viewType.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("잘못된 조회 대상입니다.");
        }

        switch (type) {
            case BOARD -> {
                return rdbBoardViewCountService;
            }

            default -> {
                throw new IllegalArgumentException("지원하지 않는 조회 대상입니다.");
            }
        }
    }
}
