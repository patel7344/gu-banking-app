package com.example.banking.service;

import com.example.banking.dao.AccountDao;
import com.example.banking.dao.TransactionDao;
import com.example.banking.model.Account;
import com.example.banking.model.Transaction;
import com.example.banking.model.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BankingServiceImpl implements BankingService {

    private final AccountDao accountDao;
    private final TransactionDao transactionDao;

    public BankingServiceImpl(AccountDao accountDao,
                              TransactionDao transactionDao) {
        this.accountDao = accountDao;
        this.transactionDao = transactionDao;
    }

    @Override
    public Optional<User> findUserByUsername(String username) {
        return accountDao.findUserByUsername(username);
    }

    @Override
    public Optional<User> findUserByBankingId(String bankingId) {
        return accountDao.findUserByBankingId(bankingId);
    }

    @Override
    public List<Transaction> getTransactionsForUser(String bankingId) {
        // all transactions where this bankingId is sender or receiver, newest first
        return transactionDao.findBySenderOrReceiverBankingId(bankingId);
    }

    @Override
    @Transactional
    public void deposit(String bankingId, BigDecimal amount, String message) {
        User user = accountDao.findUserByBankingId(bankingId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        BigDecimal newBalance = user.getBalance().add(amount);
        user.setBalance(newBalance);
        accountDao.saveUser(user);

        Transaction tx = new Transaction();
        tx.setSender(user);
        tx.setReceiver(user);
        tx.setAmount(amount);
        tx.setBalanceAfter(newBalance);
        tx.setTransactionType("DEPOSIT");
        tx.setMessage(message);
        tx.setCreatedAt(LocalDateTime.now());

        transactionDao.save(tx);
    }

    @Override
    @Transactional
    public void withdraw(String bankingId, BigDecimal amount, String message) {
        User user = accountDao.findUserByBankingId(bankingId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (user.getBalance().compareTo(amount) < 0) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        BigDecimal newBalance = user.getBalance().subtract(amount);
        user.setBalance(newBalance);
        accountDao.saveUser(user);

        Transaction tx = new Transaction();
        tx.setSender(user);
        tx.setReceiver(user);
        tx.setAmount(amount);
        tx.setBalanceAfter(newBalance);
        tx.setTransactionType("WITHDRAW");
        tx.setMessage(message);
        tx.setCreatedAt(LocalDateTime.now());

        transactionDao.save(tx);
    }

    @Override
    @Transactional
    public void transferByAccountNumber(String senderBankingId,
                                        Long receiverAccountId,
                                        BigDecimal amount,
                                        String message) {

        User sender = accountDao.findUserByBankingId(senderBankingId)
                .orElseThrow(() -> new IllegalArgumentException("Sender not found"));
        User receiver = accountDao.findUserByAccountId(receiverAccountId)
                .orElseThrow(() -> new IllegalArgumentException("Receiver not found"));

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (sender.getBalance().compareTo(amount) < 0) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        BigDecimal senderNewBalance = sender.getBalance().subtract(amount);
        BigDecimal receiverNewBalance = receiver.getBalance().add(amount);

        sender.setBalance(senderNewBalance);
        receiver.setBalance(receiverNewBalance);

        accountDao.saveUser(sender);
        accountDao.saveUser(receiver);

        Transaction tx = new Transaction();
        tx.setSender(sender);
        tx.setReceiver(receiver);
        tx.setAmount(amount);
        tx.setBalanceAfter(senderNewBalance); // sender balance after transfer
        tx.setTransactionType("TRANSFER");
        tx.setMessage(message);
        tx.setCreatedAt(LocalDateTime.now());

        transactionDao.save(tx);
    }

    @Override
    @Transactional
    public void updateUserName(String bankingId, String newName) {
        User user = accountDao.findUserByBankingId(bankingId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        user.setName(newName);
        accountDao.saveUser(user);
    }

    @Override
    @Transactional
    public void deleteUser(String bankingId) {
        User user = accountDao.findUserByBankingId(bankingId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        accountDao.deleteUserAndAccount(user);
    }

    @Override
    public boolean checkPassword(User user, String rawPassword) {
        Account account = user.getAccount();
        if (account == null) {
            return false;
        }
        // plain-text check
        return account.getPassword().equals(rawPassword);
    }
}
