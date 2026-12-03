package com.example.redis_view_count_api.nosql.service;

import com.example.redis_view_count_api.nosql.repository.BoardViewCountRepository;
import com.example.redis_view_count_api.nosql.repository.NosqlBoardViewCountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class NosqlBoardViewCountService {

    private final NosqlBoardViewCountRepository nosqlBoardViewCountRepository;
    private final BoardViewCountRepository boardViewCountRepository;

    public Long increase(Long id) {

        Long count = nosqlBoardViewCountRepository.increase(id);

        // 조회 수 100회 마다 백업 처리
        if(count % 100 == 0) {
            boardViewCountRepository.updateBoardViewCount(id, count);
        }

        return count;
    }

    public Long readCount(Long id) {
        return nosqlBoardViewCountRepository.read(id);
    }

}
