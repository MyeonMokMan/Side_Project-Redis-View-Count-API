create database view_count;

create table view_count.board_view_count (
    board_id bigint not null primary key,
    count bigint not null,
    created_date datetime
);

insert into view_count.board_view_count(board_id, count, created_date) values(1, 1, now());

select * from view_count.board_view_count;