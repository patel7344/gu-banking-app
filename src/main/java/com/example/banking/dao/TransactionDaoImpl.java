package com.example.banking.dao;

import com.example.banking.model.Transaction;
import com.example.banking.repository.TransactionRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TransactionDaoImpl implements TransactionDao {

    private final TransactionRepository transactionRepository;

    public TransactionDaoImpl(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    public Transaction save(Transaction tx) {
        return transactionRepository.save(tx);
    }

    @Override
    public List<Transaction> findBySenderOrReceiverBankingId(String bankingId) {
        // get all transactions where the given bankingId is sender or receiver
        return transactionRepository
                .findBySenderBankingIdOrReceiverBankingIdOrderByCreatedAtDesc(
                        bankingId, bankingId);
    }

    @Override
    public List<Transaction> findAll() {
        return transactionRepository.findAll();
    }
}
