package com.example.redis_view_count_api.db.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;

/*
 * 조회 수 RDB용 엔티티
 */
@Table(name = "board_view_count")
@Entity
@Getter
@ToString
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class BoardViewCount {

    @Id
    private Long boardId;

    private Long count;

    @Column(updatable = false)
    private LocalDateTime createdDate;

    public static BoardViewCount init(Long boardId, Long count) {
        BoardViewCount boardViewCount = new BoardViewCount();
        boardViewCount.boardId = boardId;
        boardViewCount.count = count;
        return boardViewCount;
    }

    public Long viewCountIncrease() {
        return ++count;
    }
}
