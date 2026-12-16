create database view_count;

create table view_count.board_view_count_backup (
    board_id bigint not null primary key,
    count bigint not null,
    created_date datetime
);

insert into view_count.board_view_count(board_id, count, created_date) values(1, 1, now());

select * from view_count.board_view_count;

create table view_count.board_view_count (
    board_id bigint not null primary key,
    count bigint not null,
    created_date datetime
);

CREATE TABLE post_view_history (
    user_id BIGINT NOT NULL COMMENT '사용자 ID',
    post_id BIGINT NOT NULL COMMENT '게시글 ID',
    last_viewed_at DATETIME(6) NOT NULL
        DEFAULT '1970-01-01 00:00:00'
        COMMENT '마지막 조회 시간',

    PRIMARY KEY (user_id, post_id),
    INDEX idx_post_id (post_id)
);
