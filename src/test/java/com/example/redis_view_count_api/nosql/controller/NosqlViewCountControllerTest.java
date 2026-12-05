package com.example.redis_view_count_api.nosql.controller;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.client.RestClient;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
class NosqlViewCountControllerTest {

    RestClient restClient = RestClient.create("http://localhost:8080");

    @Test
    void increaseAndViewTest() throws InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(100);
        CountDownLatch latch = new CountDownLatch(10000);

        for(int i=0; i<10000; i++) {
            executorService.submit(() -> {
                restClient.post()
                        .uri("/api/views/nosql/board/1/users/1")
                        .retrieve()
                        .toBodilessEntity();
                latch.countDown();
            });
        }

        latch.await();

        Long count = restClient.get()
                .uri("/api/views/nosql/{type}/{id}", "board", 1L)
                .retrieve()
                .body(Long.class);

        log.info("count = {}", count);
    }
}