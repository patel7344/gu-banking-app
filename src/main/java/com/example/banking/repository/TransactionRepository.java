package com.example.banking.repository;

import com.example.banking.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    // Used by DAO to get history for a given bankingId
    List<Transaction> findBySenderBankingIdOrReceiverBankingIdOrderByCreatedAtDesc(
            String senderBankingId, String receiverBankingId);
}
