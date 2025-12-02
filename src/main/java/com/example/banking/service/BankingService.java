package com.example.banking.service;

import com.example.banking.model.Transaction;
import com.example.banking.model.User;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface BankingService {

    Optional<User> findUserByUsername(String username);

    Optional<User> findUserByBankingId(String bankingId);

    List<Transaction> getTransactionsForUser(String bankingId);

    void deposit(String bankingId, BigDecimal amount, String message);

    void withdraw(String bankingId, BigDecimal amount, String message);

    void transferByAccountNumber(String senderBankingId,
                                 Long receiverAccountId,
                                 BigDecimal amount,
                                 String message);

    void updateUserName(String bankingId, String newName);

    void deleteUser(String bankingId);

    // NEW: password check using linked Account
    boolean checkPassword(User user, String rawPassword);
}
