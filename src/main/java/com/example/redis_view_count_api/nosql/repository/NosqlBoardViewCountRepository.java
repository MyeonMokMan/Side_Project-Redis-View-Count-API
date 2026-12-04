package com.example.redis_view_count_api.nosql.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;

import java.time.Duration;

@Repository
@RequiredArgsConstructor
public class NosqlBoardViewCountRepository implements NosqlViewCountRepository {

    private final StringRedisTemplate stringRedisTemplate;

    private static final String VIEW_KEY_FORMAT = "view::board::%s::view_count";
    private static final String LOCK_FORMAT = "view::board::%s::user::%s::lock";

    /*
    * 조회 수 증가
    */
    @Override
    public Long increase(Long boardId) {
        return stringRedisTemplate.opsForValue().increment(generatedViewKey(boardId));
    }

    /*
    * 조회 수 조회
    */
    @Override
    public Long read(Long boardId) {
        String count = stringRedisTemplate.opsForValue().get(generatedViewKey(boardId));
        return count == null ? 0L : Long.parseLong(count);
    }

    /*
    * 중복 조회 방지를 위한 TTL 설정
    */
    public boolean lock(Long boardId, Long userId, Duration ttl) {
        String key = generatedLockKey(boardId, userId);
        return stringRedisTemplate.opsForValue().setIfAbsent(key, "", ttl);
    }

    private String generatedViewKey(Long boardId) {
        return String.format(VIEW_KEY_FORMAT, boardId);
    }

    private String generatedLockKey(Long boardId, Long userId) { return String.format(LOCK_FORMAT, boardId, userId); }
}
