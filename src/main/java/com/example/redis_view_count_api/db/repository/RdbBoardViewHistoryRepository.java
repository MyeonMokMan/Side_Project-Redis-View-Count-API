package com.example.redis_view_count_api.db.repository;

import com.example.redis_view_count_api.db.entity.BoardViewHistory;
import com.example.redis_view_count_api.db.entity.BoardViewHistoryId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RdbBoardViewHistoryRepository extends JpaRepository<BoardViewHistory, BoardViewHistoryId> {

}
