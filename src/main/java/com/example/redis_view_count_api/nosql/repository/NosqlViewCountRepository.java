package com.example.redis_view_count_api.nosql.repository;

public interface NosqlViewCountRepository {

    Long increase(Long id);

    Long read(Long id);

}
