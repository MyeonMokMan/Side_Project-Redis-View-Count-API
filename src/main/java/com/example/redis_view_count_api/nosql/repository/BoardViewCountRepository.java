package com.example.redis_view_count_api.nosql.repository;

import com.example.redis_view_count_api.nosql.entity.BoardViewCount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BoardViewCountRepository extends JpaRepository<BoardViewCount, Long> {
}
