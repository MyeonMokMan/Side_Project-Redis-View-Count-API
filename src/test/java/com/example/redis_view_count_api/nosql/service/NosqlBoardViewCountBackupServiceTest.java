package com.example.redis_view_count_api.nosql.service;

import com.example.redis_view_count_api.nosql.repository.BoardViewCountRepository;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Slf4j
class NosqlBoardViewCountBackupServiceTest {

    @Autowired
    NosqlBoardViewCountService nosqlBoardViewCountService;

    @Autowired
    BoardViewCountRepository boardViewCountRepository;

    @Test
    void increase() throws InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(100);
        CountDownLatch countDownLatch = new CountDownLatch(10001);

        long start = System.currentTimeMillis();

        for(int i=0; i<10001; i++) {
            executorService.submit(() -> {
                    nosqlBoardViewCountService.increase(1L, 1L);
                    countDownLatch.countDown();
                }
            );
        }
        countDownLatch.await();

        long end = System.currentTimeMillis();

        log.info("조회 수 = {}", nosqlBoardViewCountService.read(1L));
        log.info("백업 조회 수 = {}", boardViewCountRepository.findCountByBoardId(1L).get());
        log.info("실행 시간 = {} ms", end-start);
    }

}