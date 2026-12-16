package com.example.redis_view_count_api.db.controller;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.test.annotation.Rollback;
import org.springframework.web.client.RestClient;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
class RdbViewCountControllerTest {

    RestClient restClient = RestClient.create("http://localhost:8080");

    @Test
    @Rollback(value = false)
    void increaseAndViewTest() throws InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(100);
        CountDownLatch latch = new CountDownLatch(10000);

        for(int i=1; i<=10000; i++) {
            int a = i;
            executorService.submit(() -> {
                restClient.post()
                        .uri("/api/views/rdb/{type}/{id}/users/{userId}", "board", 1L, a)
                        .retrieve()
                        .toBodilessEntity();
                latch.countDown();
            });
        }

        latch.await();

        Long count = restClient.get()
                .uri("/api/views/rdb/{type}/{id}", "board", 1L)
                .retrieve()
                .body(Long.class);

        log.info("count = {}", count);
    }

}