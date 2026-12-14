package com.example.redis_view_count_api.db.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;

@Table(name = "board_view_history")
@Entity
@Getter
@ToString
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class BoardViewHistory {

    @EmbeddedId
    private BoardViewHistoryId boardViewHistoryId;

    @Column(name = "last_viewed_date", nullable = false)
    private LocalDateTime lastViewedDate;

    public BoardViewHistory(BoardViewHistoryId boardViewHistoryId) {
        this.boardViewHistoryId = boardViewHistoryId;
        this.lastViewedDate = LocalDateTime.now();
    }

    public boolean isExpired() {
        return lastViewedDate.isBefore(
                LocalDateTime.now().minusMinutes(10)
        ) || lastViewedDate.isEqual(
                LocalDateTime.now().minusMinutes(10)
        );
    }

    public void updateLastViewedAt() {
        this.lastViewedDate = LocalDateTime.now();
    }
}
