package com.example.redisviewcountapi.db.service;

public interface RdbViewCountService {

    Long increase(Long id, Long userId);

    Long read(Long id);
}
