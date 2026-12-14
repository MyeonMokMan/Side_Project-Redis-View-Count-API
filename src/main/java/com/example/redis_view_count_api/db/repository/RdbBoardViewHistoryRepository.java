package com.example.redis_view_count_api.db.repository;

import com.example.redis_view_count_api.db.entity.BoardViewHistory;
import com.example.redis_view_count_api.db.entity.BoardViewHistoryId;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public interface RdbBoardViewHistoryRepository extends JpaRepository<BoardViewHistory, BoardViewHistoryId> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query(value = "select bvh from BoardViewHistory bvh WHERE " +
            "bvh.boardViewHistoryId = :boardViewHistoryId")
    Optional<BoardViewHistory> findByUserIdAndBoardIdWithLock(
        @Param("boardViewHistoryId") BoardViewHistoryId boardViewHistoryId
    );

    @Modifying
    @Query(value = "INSERT IGNORE INTO board_view_history (user_id, board_id, last_viewed_date) " +
            "VALUES(:userId, :boardId, NOW())", nativeQuery = true)
    @Transactional
    int insertIfAbsent(
            @Param("userId") Long userId,
            @Param("boardId") Long boardId
    );

    @Modifying
    @Query(value = """
        UPDATE board_view_history
        SET last_viewed_date = NOW()
        WHERE user_id = :userId
          AND board_id = :boardId
          AND last_viewed_date <= DATE_SUB(NOW(), INTERVAL 10 MINUTE)
        """, nativeQuery = true)
    @Transactional
    int updateIfExpired(
            @Param("userId") Long userId,
            @Param("boardId") Long boardId
    );
}
