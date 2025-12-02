package com.example.banking.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {

    @Id
    @Column(length = 36)
    private String uuid; // stored as VARCHAR(36)

    @ManyToOne
    @JoinColumn(name = "account_id", referencedColumnName = "id")
    private Account account;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(name = "banking_id", nullable = false, length = 36, unique = true)
    private String bankingId;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal balance;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    public User() {
    }

    public User(String uuid,
                Account account,
                String name,
                String bankingId,
                BigDecimal balance,
                LocalDateTime createdAt) {
        this.uuid = uuid;
        this.account = account;
        this.name = name;
        this.bankingId = bankingId;
        this.balance = balance;
        this.createdAt = createdAt;
    }

    public String getUuid() {
        return uuid;
    }
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public Account getAccount() {
        return account;
    }
    public void setAccount(Account account) {
        this.account = account;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getBankingId() {
        return bankingId;
    }
    public void setBankingId(String bankingId) {
        this.bankingId = bankingId;
    }

    public BigDecimal getBalance() {
        return balance;
    }
    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "User{uuid='" + uuid + "', name='" + name + "', bankingId='" + bankingId +
                "', balance=" + balance + "}";
    }
}
