package com.example.redisviewcountapi.nosql.service;

public interface NoSqlViewCountService {

    Long increase(Long id, Long userId);

    Long read(Long id);
}
