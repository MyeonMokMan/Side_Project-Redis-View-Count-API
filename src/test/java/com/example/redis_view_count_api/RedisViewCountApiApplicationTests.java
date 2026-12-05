package com.example.redis_view_count_api;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@Slf4j
class RedisViewCountApiApplicationTests {

	@Test
	void main() {
		contextLoads(3, 2);
	}

	@Test
	void contextLoads(int num1, int num2) {

		log.info("result = {}", (int) ((double)num1 / num2  * 1000));
	}

}
