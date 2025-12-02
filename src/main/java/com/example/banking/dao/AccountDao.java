package com.example.banking.dao;

import com.example.banking.model.Account;
import com.example.banking.model.User;
import com.example.banking.repository.AccountRepository;
import com.example.banking.repository.UserRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class AccountDao {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;

    public AccountDao(AccountRepository accountRepository,
                      UserRepository userRepository) {
        this.accountRepository = accountRepository;
        this.userRepository = userRepository;
    }

    // ----- ACCOUNT -----

    public Account saveAccount(Account account) {
        return accountRepository.save(account);
    }

    public Optional<Account> findAccountByName(String name) {
        return accountRepository.findByName(name);
    }

    public Optional<Account> findAccountById(Long id) {
        return accountRepository.findById(id);
    }

    public List<Account> findAllAccounts() {
        return accountRepository.findAll();
    }

    // ----- USER -----

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    // Login by username (name not unique -> pick first)
    public Optional<User> findUserByUsername(String username) {
        List<User> users = userRepository.findByName(username);
        if (users.isEmpty()) {
            return Optional.empty();
        }
        // If there are duplicates, return the first one
        return Optional.of(users.get(0));
    }

    public Optional<User> findUserByBankingId(String bankingId) {
        return userRepository.findByBankingId(bankingId);
    }

    // used for transfer by account number
    public Optional<User> findUserByAccountId(Long accountId) {
        return userRepository.findByAccountId(accountId);
    }

    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

    // delete user + linked account (via User.account relation)
    public void deleteUserAndAccount(User user) {
        // delete user first
        userRepository.delete(user);

        // then delete linked account via relation
        Account account = user.getAccount();
        if (account != null && account.getId() != null) {
            accountRepository.deleteById(account.getId());
        }
    }
}
