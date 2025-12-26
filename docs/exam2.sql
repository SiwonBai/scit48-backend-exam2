use test;

-- 시험에 응시한 학생이 입력한 개인정보와 답안을 저장할 테이블 생성
-- drop table exam2_user;
create table exam2_user
(
    exam_id        int auto_increment primary key,   -- 응시번호(기본키)
    name           varchar(50)      not null,        -- 이름
    email          varchar(100)     not null,        -- 이메일
    password       varchar(100)     not null,        -- 비밀번호
    q1        varchar(10)      not null,        -- 1번 답
    q2        varchar(10)      not null,        -- 2번 답
    q3        varchar(10)      not null,        -- 3번 답
    q4        varchar(50)      not null,        -- 4번 답
    q5        varchar(50)      not null,        -- 5번 답
    score          int,                              -- 점수
    result    tinyint(1),
    exam_date      timestamp default current_timestamp,   -- 응시 날짜
    constraint uq_exam_email unique (email)          -- 이메일 중복 방지
);

select * from exam2_user;

-- 학생 응시정보 테이블에 저장할 테스트용 데이터 5 개 입력용 insert 구문
insert into exam2_user
(name, email, password, q1, q2, q3, q4, q5, score, result, exam_date)
values
    ('정한', 'junghan@gmail.com', '0000', '2', '3', '1', 'extends', 'try', 100, 1, '2025-12-10 09:15:00'),
    ('정국', 'jeongkook@naver.com', '0000', '2', '3', '1', 'extends', 'catch', 85, 1, '2025-12-03 13:20:00'),
    ('민규', 'mingyu@gmail.com', '0000', '2', '2', '1', 'extends', 'try', 60, 0, '2025-12-12 18:45:00'),
    ('원우', 'wonwoo@naver.com', '0000', '1', '3', '4', 'class', 'try', 30, 0, '2025-12-25 10:05:00'),
    ('승철', 'seungcheol@gmail.com', '0000', '2', '3', '4', 'extends', 'throws', 75, 1, '2025-12-19 08:40:00');



-- 시험문제의 정답을 저장한 테이블 생성
create table exam2_answer (
  question_no   int primary key,    -- 문항 번호
  answer        varchar(50) not null  -- 정답
);

-- 정답 테이블에 저장할 정답데이터 입력 insert 구문
insert into exam2_answer values
    (1, '2'),
    (2, '3'),
    (3, '1'),
    (4, 'extends'),
    (5, 'try');

