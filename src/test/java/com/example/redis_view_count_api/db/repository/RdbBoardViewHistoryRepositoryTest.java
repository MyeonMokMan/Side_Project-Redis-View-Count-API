package com.example.redis_view_count_api.db.repository;

import com.example.redis_view_count_api.db.entity.BoardViewHistory;
import com.example.redis_view_count_api.db.entity.BoardViewHistoryId;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class RdbBoardViewHistoryRepositoryTest {

    @Autowired
    RdbBoardViewHistoryRepository rdbBoardViewHistoryRepository;

    @PersistenceContext
    EntityManager em;

    @Test
    @Transactional
    void insertTest() {
        // given
        BoardViewHistoryId boardViewHistoryId = new BoardViewHistoryId(1L, 1L);
        BoardViewHistory boardViewHistory = new BoardViewHistory(boardViewHistoryId);

        // when
        BoardViewHistory save = rdbBoardViewHistoryRepository.save(boardViewHistory);
        em.flush();
        em.clear();

        // then
        Assertions.assertThat(save.getBoardViewHistoryId().getUserId()).isEqualTo(1L);
        Assertions.assertThat(save.getBoardViewHistoryId().getBoardId()).isEqualTo(1L);
    }
}