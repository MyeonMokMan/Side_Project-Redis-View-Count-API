package com.example.redis_view_count_api.nosql.repository;

import com.example.redis_view_count_api.nosql.entity.BoardViewCountBackup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BoardViewCountBackupRepository extends JpaRepository<BoardViewCountBackup, Long> {

    @Query(
            value = "update board_view_count_backup set count = :count " +
                    "where board_id = :boardId and count < :count",
            nativeQuery = true
    )
    @Modifying
    int updateBoardViewCount(@Param("boardId") Long boardId, @Param("count") Long count);

    @Query("select b.count from BoardViewCountBackup b where b.boardId = :boardId")
    Optional<Long> findCountByBoardId(@Param("boardId") Long boardId);
}
