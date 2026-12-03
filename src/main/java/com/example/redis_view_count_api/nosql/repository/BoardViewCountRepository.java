package com.example.redis_view_count_api.nosql.repository;

import com.example.redis_view_count_api.nosql.entity.BoardViewCount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BoardViewCountRepository extends JpaRepository<BoardViewCount, Long> {

    @Query(
            value = "update board_view_count set count = :count " +
                    "where board_id = :board_id and count < :count",
            nativeQuery = true
    )
    @Modifying
    int updateBoardViewCount(@Param("board_id") Long board_id, @Param("count") Long count);

    @Query("select b.count from BoardViewCount b where b.boardId = :board_id")
    Optional<Long> findCountByBoardId(@Param("board_id") Long board_id);
}
