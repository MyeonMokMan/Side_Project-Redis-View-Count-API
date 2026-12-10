package com.example.redis_view_count_api.db.service;

import com.example.redis_view_count_api.db.entity.BoardViewCount;
import com.example.redis_view_count_api.db.repository.RdbBoardViewCountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class RdbBoardViewCountService implements RdbViewCountService {

    private final RdbBoardViewCountRepository rdbBoardViewCountRepository;

    @Override
    public Long increase(Long boardId, Long userId) {

        // 비관적 락

        // null이 나올 경우 insert

        // 10분 이후면 조회 수 증가
        rdbBoardViewCountRepository.updateBoardViewCount(boardId);

        Optional<BoardViewCount> optionalBoardViewCount = rdbBoardViewCountRepository.findById(boardId);

        return optionalBoardViewCount
                .map(BoardViewCount::getCount)
                .orElse(0L);
    }

    @Override
    @Transactional(readOnly = true)
    public Long read(Long boardId) {
        Optional<BoardViewCount> optionalBoardViewCount = rdbBoardViewCountRepository.findById(boardId);
        return optionalBoardViewCount
                .map(BoardViewCount::getCount)
                .orElse(0L);
    }

    public Long increaseNoLock(Long boardId) {
        // 조회 업데이트
        rdbBoardViewCountRepository.updateBoardViewCount(boardId);
        Optional<BoardViewCount> optionalBoardViewCount = rdbBoardViewCountRepository.findById(boardId);

        return optionalBoardViewCount
                .map(BoardViewCount::getCount)
                .orElse(0L);
    }
}
