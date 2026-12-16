package com.example.redis_view_count_api.db.entity;

import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Getter
@NoArgsConstructor
@EqualsAndHashCode
@Embeddable
public class BoardViewHistoryId implements Serializable {

    private Long userId;
    private Long boardId;

    public BoardViewHistoryId(Long userId, Long boardId) {
        this.userId = userId;
        this.boardId = boardId;
    }
}
