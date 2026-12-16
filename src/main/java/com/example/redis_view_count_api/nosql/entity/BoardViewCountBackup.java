package com.example.redis_view_count_api.nosql.entity;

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
 * 조회 수 백업용 엔티티
 */
@Table(name = "board_view_count_backup")
@Entity
@Getter
@ToString
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class BoardViewCountBackup {

    @Id
    private Long boardId;

    private Long count;

    @Column(updatable = false)
    private LocalDateTime createdDate;

    public static BoardViewCountBackup init(Long boardId, Long count) {
        BoardViewCountBackup boardViewCountBackup = new BoardViewCountBackup();
        boardViewCountBackup.boardId = boardId;
        boardViewCountBackup.count = count;
        return boardViewCountBackup;
    }

}
