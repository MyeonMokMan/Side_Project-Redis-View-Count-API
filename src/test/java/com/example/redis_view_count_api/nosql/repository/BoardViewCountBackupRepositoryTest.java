package com.example.redis_view_count_api.nosql.repository;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Slf4j
class BoardViewCountBackupRepositoryTest {

    @Autowired
    BoardViewCountBackupRepository boardViewCountBackupRepository;

    @Test
    void findBoardViewCount() {
        log.info(boardViewCountBackupRepository.findById(1L).get().toString());
    }
}