-- src/main/resources/schema.sql
-- R2DBC doesn't auto-create tables like JPA does

CREATE TABLE IF NOT EXISTS authors
(
    id
    BIGINT
    AUTO_INCREMENT
    PRIMARY
    KEY,
    name
    VARCHAR
(
    255
) NOT NULL,
    email VARCHAR
(
    255
) NOT NULL
    );

CREATE TABLE IF NOT EXISTS posts
(
    id
    BIGINT
    AUTO_INCREMENT
    PRIMARY
    KEY,
    title
    VARCHAR
(
    255
) NOT NULL,
    content TEXT,
    author_id BIGINT NOT NULL
    );