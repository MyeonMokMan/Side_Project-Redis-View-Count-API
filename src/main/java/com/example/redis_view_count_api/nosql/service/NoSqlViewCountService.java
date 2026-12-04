package com.example.redis_view_count_api.nosql.service;

public interface NoSqlViewCountService {

    Long increase(Long id, Long userId);

    Long read(Long id);
}
