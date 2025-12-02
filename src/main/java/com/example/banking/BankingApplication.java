package com.example.banking;

import com.example.banking.repository.AccountRepository;
import com.example.banking.repository.UserRepository;
import com.example.banking.repository.TransactionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BankingApplication {

    public static void main(String[] args) {
        SpringApplication.run(BankingApplication.class, args);
    }

    @Bean
    public CommandLineRunner demo(AccountRepository accountRepo,
                                  UserRepository userRepo,
                                  TransactionRepository txRepo) {
        return args -> {
            System.out.println("=== ACCOUNTS ===");
            accountRepo.findAll().forEach(System.out::println);

            System.out.println("\n=== USERS ===");
            userRepo.findAll().forEach(System.out::println);

            System.out.println("\n=== TRANSACTIONS ===");
            txRepo.findAll().forEach(System.out::println);
        };
    }
}
