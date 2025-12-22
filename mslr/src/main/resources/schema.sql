CREATE DATABASE IF NOT EXISTS mslr_db;
USE mslr_db;
CREATE TABLE scc_codes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(50) NOT NULL UNIQUE,
    used BOOLEAN DEFAULT FALSE
);
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    date_of_birth DATE NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'VOTER',
    scc_id BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_user_scc
        FOREIGN KEY (scc_id)
        REFERENCES scc_codes(id)
);
CREATE TABLE referendums (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    status VARCHAR(20) NOT NULL DEFAULT 'CREATED',
    start_time TIMESTAMP NULL,
    end_time TIMESTAMP NULL
);
CREATE TABLE referendum_options (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    referendum_id BIGINT NOT NULL,
    option_text VARCHAR(255) NOT NULL,
    vote_count INT DEFAULT 0,
    CONSTRAINT fk_option_referendum
        FOREIGN KEY (referendum_id)
        REFERENCES referendums(id)
        ON DELETE CASCADE
);
CREATE TABLE votes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    referendum_id BIGINT NOT NULL,
    option_id BIGINT NOT NULL,
    voted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_vote_user
        FOREIGN KEY (user_id)
        REFERENCES users(id),
    CONSTRAINT fk_vote_referendum
        FOREIGN KEY (referendum_id)
        REFERENCES referendums(id),
    CONSTRAINT fk_vote_option
        FOREIGN KEY (option_id)
        REFERENCES referendum_options(id),
    CONSTRAINT unique_vote_per_user
        UNIQUE (user_id, referendum_id)
);
SHOW TABLES;
