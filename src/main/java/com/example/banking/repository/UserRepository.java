package com.example.banking.repository;

import com.example.banking.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, String> {

    // Now returns a list, because usernames are not unique
    List<User> findByName(String name);

    Optional<User> findByBankingId(String bankingId);

    // For transfer by account number (if you use account relation)
    Optional<User> findByAccountId(Long accountId);
}
