package com.example.redis_view_count_api.nosql.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/*
 * 조회 수 백업용 엔티티
 */
@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ViewCount {

    @Id
    private Long boardId;
    private Long count;

    public static ViewCount init(Long boardId, Long count) {
        ViewCount viewCount = new ViewCount();
        viewCount.boardId = boardId;
        viewCount.count = count;
        return viewCount;
    }

}
