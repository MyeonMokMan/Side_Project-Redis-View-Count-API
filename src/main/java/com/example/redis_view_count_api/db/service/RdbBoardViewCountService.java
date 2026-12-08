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

        // 10분 마다 조회 하는 로직

        // 조회 업데이트
        Optional<BoardViewCount> optionalBoardViewCount = rdbBoardViewCountRepository.findById(boardId);
        BoardViewCount boardViewCount = optionalBoardViewCount.orElseThrow();
        Long viewCount = boardViewCount.viewCountIncrease();

        return viewCount;
    }

    @Override
    @Transactional(readOnly = true)
    public Long read(Long boardId) {
        Optional<BoardViewCount> optionalBoardViewCount = rdbBoardViewCountRepository.findById(boardId);
        return optionalBoardViewCount.orElseThrow().getCount();
    }

    public Long increaseNoLock(Long boardId) {
        // 조회 업데이트
        //Optional<BoardViewCount> optionalBoardViewCount = rdbBoardViewCountRepository.findById(boardId);
        //BoardViewCount boardViewCount = optionalBoardViewCount.orElseThrow();
        //Long viewCount = boardViewCount.viewCountIncrease();

        Long viewCount = rdbBoardViewCountRepository.updateBoardViewCount(boardId);

        return viewCount;
    }
}
