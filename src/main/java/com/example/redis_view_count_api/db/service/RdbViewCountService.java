package com.example.redis_view_count_api.db.service;

public interface RdbViewCountService {

    Long increase(Long id, Long userId);

    Long read(Long id);
}
