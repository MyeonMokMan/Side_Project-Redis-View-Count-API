package com.example.redis_view_count_api.db.service;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import java.time.LocalDateTime;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@SpringBootTest
@Slf4j
class RdbBoardViewCountServiceTest {

    @Autowired
    RdbBoardViewCountService rdbBoardViewCountService;

    /*
    * 10분 잠금 없는 조회 수 증가
    */
    @Test
    @Rollback(value = false)
    void stressTestRdbBoardViewCountUpdate() throws InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(100);
        CountDownLatch countDownLatch = new CountDownLatch(10000);

        long start = System.currentTimeMillis();

        for(int i=0; i<10000; i++) {
            executorService.submit(() -> {
                        rdbBoardViewCountService.increaseNoLock(1L);
                        countDownLatch.countDown();
                    }
            );
        }
        countDownLatch.await();

        long end = System.currentTimeMillis();

        log.info("result = {}", rdbBoardViewCountService.read(1L));
        log.info("실행 시간 = {} ms", end-start);
    }

    /*
    * 10분 후 조회 수 증가
    */
    @Test
    @Rollback(value = false)
    void stressTestRdbBoardViewCountUpdateWithLock() throws InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(100);
        CountDownLatch countDownLatch = new CountDownLatch(10000);

        long start = System.currentTimeMillis();

        for(int i=0; i<10000; i++) {
            executorService.submit(() -> {
                        rdbBoardViewCountService.increase(1L, 1L);
                        countDownLatch.countDown();
                    }
            );
        }
        countDownLatch.await();

        long end = System.currentTimeMillis();

        log.info("result = {}", rdbBoardViewCountService.read(1L));
        log.info("실행 시간 = {} ms", end-start);
    }

    @Test
    void printTime() {
        log.info(LocalDateTime.now().toString());
    }

}