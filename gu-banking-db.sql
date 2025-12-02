DROP DATABASE IF EXISTS gu_banking;
CREATE DATABASE gu_banking;
USE gu_banking;

DROP TABLE IF EXISTS transactions;
DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS accounts;

CREATE TABLE accounts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    permission VARCHAR(50)
);

CREATE TABLE users (
    uuid CHAR(36) PRIMARY KEY,
    name VARCHAR(100),
    account_id BIGINT NOT NULL UNIQUE,
    banking_id CHAR(36) UNIQUE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    balance DECIMAL(12,2) DEFAULT 0,
    FOREIGN KEY (account_id) REFERENCES accounts(id)
);

CREATE TABLE transactions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    sender_banking_id   CHAR(36),
    receiver_banking_id CHAR(36),

    transaction_type VARCHAR(20) NOT NULL,
    amount DECIMAL(12,2) NOT NULL,
    balance_after DECIMAL(12,2) NOT NULL,
    message VARCHAR(255),

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (sender_banking_id) REFERENCES users(banking_id),
    FOREIGN KEY (receiver_banking_id) REFERENCES users(banking_id)
);
