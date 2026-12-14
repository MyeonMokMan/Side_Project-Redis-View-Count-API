package com.example.redis_view_count_api.db.repository;

import com.example.redis_view_count_api.db.entity.BoardViewCount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface RdbBoardViewCountRepository extends JpaRepository<BoardViewCount, Long> {

    @Query(
            value = "update board_view_count set count = count+1 " +
                    "where board_id = :boardId",
            nativeQuery = true
    )
    @Modifying
    @Transactional
    int updateBoardViewCount(@Param("boardId") Long boardId);
}
