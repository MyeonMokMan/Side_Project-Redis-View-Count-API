package com.example.redis_view_count_api.nosql.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class NosqlBoardViewCountRepository implements NosqlViewCountRepository {

    private final StringRedisTemplate stringRedisTemplate;

    private static final String key = "view::board::%s::view_count";

    @Override
    public Long increase(Long id) {
        return stringRedisTemplate.opsForValue().increment(generatedKey(id));
    }

    @Override
    public Long read(Long id) {
        String count = stringRedisTemplate.opsForValue().get(generatedKey(id));
        return count == null ? 0L : Long.parseLong(count);
    }

    private String generatedKey(Long id) {
        return String.format(key, id);
    }
}
