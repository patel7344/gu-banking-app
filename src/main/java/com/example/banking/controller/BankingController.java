package com.example.banking.controller;

import com.example.banking.model.Account;
import com.example.banking.model.User;
import com.example.banking.model.Transaction;
import com.example.banking.repository.AccountRepository;
import com.example.banking.repository.UserRepository;
import com.example.banking.repository.TransactionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/banking")
public class BankingController {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;
    private final TransactionRepository transactionRepository;

    public BankingController(AccountRepository accountRepository,
                             UserRepository userRepository,
                             TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.userRepository = userRepository;
        this.transactionRepository = transactionRepository;
    }

    // --- Accounts ---

    @GetMapping("/accounts")
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    // look up account by username (accounts.name)
    @GetMapping("/accounts/by-name/{username}")
    public ResponseEntity<Account> getAccountByName(@PathVariable String username) {
        Optional<Account> accountOpt = accountRepository.findByName(username);
        return accountOpt.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // --- Users ---

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @GetMapping("/users/{uuid}")
    public ResponseEntity<User> getUserByUuid(@PathVariable String uuid) {
        return userRepository.findById(uuid)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // --- Transactions ---

    @GetMapping("/transactions")
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }
}
