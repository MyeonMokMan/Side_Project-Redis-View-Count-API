package com.example.redisviewcountapi.nosql.repository;

public interface NosqlViewCountRepository {

    Long increase(Long id);

    Long read(Long id);

}
