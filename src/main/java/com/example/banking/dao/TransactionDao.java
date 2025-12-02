package com.example.banking.dao;

import com.example.banking.model.Transaction;

import java.util.List;

public interface TransactionDao {

    Transaction save(Transaction tx);

    // All transactions where this bankingId is sender or receiver, newest first
    List<Transaction> findBySenderOrReceiverBankingId(String bankingId);

    List<Transaction> findAll();
}
