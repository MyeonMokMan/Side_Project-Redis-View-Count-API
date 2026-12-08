package com.example.redis_view_count_api.db.repository;

import com.example.redis_view_count_api.db.entity.BoardViewCount;
import lombok.extern.slf4j.Slf4j;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@SpringBootTest
@Slf4j
class RdbBoardViewCountRepositoryTest {

    @Autowired
    RdbBoardViewCountRepository rdbBoardViewCountRepository;

    @Test
    @Transactional
    void viewCountUpdate() {
        // given
        Optional<BoardViewCount> boardViewCountOptional = rdbBoardViewCountRepository.findById(1L);
        // when
        BoardViewCount boardViewCount = boardViewCountOptional.orElseGet(() -> {
            throw new IllegalStateException("존재하지 않는 게시물입니다.");
        });
        boardViewCount.viewCountIncrease();
        // then
        Assertions.assertThat(boardViewCount.getCount()).isEqualTo(1L);
    }

}