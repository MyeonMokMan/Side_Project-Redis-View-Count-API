package com.example.redis_view_count_api.nosql.service;

import com.example.redis_view_count_api.nosql.repository.BoardViewCountBackupRepository;
import com.example.redis_view_count_api.nosql.repository.NosqlBoardViewCountRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class NosqlBoardViewCountService implements NoSqlViewCountService {

    private final NosqlBoardViewCountRepository nosqlBoardViewCountRepository;
    private final BoardViewCountBackupRepository boardViewCountBackupRepository;

    private static final Duration LOCK_TTL = Duration.ofMinutes(10);

    @Override
    public Long increase(Long boardId, Long userId) {

        // 10분 마다 조회 하는 로직
        if(!nosqlBoardViewCountRepository.lock(boardId, userId, LOCK_TTL)) {
            return nosqlBoardViewCountRepository.read(boardId);
        }

        Long count = nosqlBoardViewCountRepository.increase(boardId);
        // 조회 수 100회 마다 백업 처리
        if(count % 100 == 0) {
            boardViewCountBackupRepository.updateBoardViewCount(boardId, count);
        }

        return count;
    }

    @Override
    public Long read(Long id) {
        return nosqlBoardViewCountRepository.read(id);
    }

}
