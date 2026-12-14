package com.example.redis_view_count_api.db.service;

import com.example.redis_view_count_api.db.entity.BoardViewCount;
import com.example.redis_view_count_api.db.entity.BoardViewHistory;
import com.example.redis_view_count_api.db.entity.BoardViewHistoryId;
import com.example.redis_view_count_api.db.repository.RdbBoardViewCountRepository;
import com.example.redis_view_count_api.db.repository.RdbBoardViewHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class RdbBoardViewCountService implements RdbViewCountService {

    private final RdbBoardViewCountRepository rdbBoardViewCountRepository;
    private final RdbBoardViewHistoryRepository rdbBoardViewHistoryRepository;

    @Override
    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    public Long increase(Long boardId, Long userId) {
        // 조회 이력 신규 생성
        int inserted = rdbBoardViewHistoryRepository.insertIfAbsent(userId, boardId);
        if(inserted == 1) {
            rdbBoardViewCountRepository.updateBoardViewCount(boardId);
            return read(boardId);
        }

        // 기존 조회 이력이면 비관적 락 획득
        /*BoardViewHistoryId boardViewHistoryId = new BoardViewHistoryId(boardId, userId);
        BoardViewHistory byUserIdAndBoardIdWithLock = rdbBoardViewHistoryRepository
                .findByUserIdAndBoardIdWithLock(boardViewHistoryId)
                .orElseThrow();

        // 10분 이내 재조회라면 조회 수만 리턴
        if(!byUserIdAndBoardIdWithLock.isExpired()) {
            return read(boardId);
        }*/

        int result = rdbBoardViewHistoryRepository.updateIfExpired(userId, boardId);
        if(result == 1) {
            // 10분 이후면 조회 수 증가
            rdbBoardViewCountRepository.updateBoardViewCount(boardId);
        }

        return read(boardId);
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
