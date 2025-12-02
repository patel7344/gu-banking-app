package com.example.banking.controller;

import com.example.banking.model.Transaction;
import com.example.banking.model.User;
import com.example.banking.service.BankingService;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@Component
public class ConsoleBankingController {

    private final BankingService bankingService;
    private final Scanner scanner = new Scanner(System.in);

    public ConsoleBankingController(BankingService bankingService) {
        this.bankingService = bankingService;
    }

    public void start() {
        System.out.println("=== Welcome to GU Banking ===");

        while (true) {
            printMenu();
            System.out.print("Enter choice: ");
            int choice = readInt();

            switch (choice) {
                case 1 -> createAccount();
                case 2 -> makeDeposit();
                case 3 -> makeWithdrawal();
                case 4 -> updateAccountInformation();
                case 5 -> retrieveAccountDetails();
                case 6 -> deleteAccount();
                case 7 -> {
                    System.out.println("Exiting. Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void printMenu() {
        System.out.println("---------- MENU ----------");
        System.out.println("1. Create Bank Account");
        System.out.println("2. Make a Deposit");
        System.out.println("3. Make a Withdrawal");
        System.out.println("4. Update Account Information");
        System.out.println("5. Retrieve Account Details");
        System.out.println("6. Delete Account");
        System.out.println("7. Exit");
        System.out.println("--------------------------");
    }

    private int readInt() {
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number.");
            scanner.nextLine();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return value;
    }

    private void createAccount() {
        // System.out.print("Enter username: ");
        // String username = scanner.nextLine();

        // In your real code you probably create account + user via a service,
        // here only show placeholder:
        System.out.println("Create account feature is handled by web UI in this version.");
    }

    private void makeDeposit() {
        System.out.print("Enter banking ID: ");
        String bankingId = scanner.nextLine();

        Optional<User> userOpt = bankingService.findUserByBankingId(bankingId);
        if (userOpt.isEmpty()) {
            System.out.println("User not found.");
            return;
        }

        System.out.print("Enter amount to deposit: ");
        BigDecimal amount = scanner.nextBigDecimal();
        scanner.nextLine(); // consume newline

        try {
            bankingService.deposit(bankingId, amount, "Console deposit");
            System.out.println("Deposit successful.");
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private void makeWithdrawal() {
        System.out.print("Enter banking ID: ");
        String bankingId = scanner.nextLine();

        Optional<User> userOpt = bankingService.findUserByBankingId(bankingId);
        if (userOpt.isEmpty()) {
            System.out.println("User not found.");
            return;
        }

        System.out.print("Enter amount to withdraw: ");
        BigDecimal amount = scanner.nextBigDecimal();
        scanner.nextLine(); // consume newline

        try {
            bankingService.withdraw(bankingId, amount, "Console withdrawal");
            System.out.println("Withdrawal successful.");
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private void updateAccountInformation() {
        System.out.print("Enter banking ID: ");
        String bankingId = scanner.nextLine();

        Optional<User> userOpt = bankingService.findUserByBankingId(bankingId);
        if (userOpt.isEmpty()) {
            System.out.println("User not found.");
            return;
        }

        System.out.print("Enter new username: ");
        String newName = scanner.nextLine();

        try {
            bankingService.updateUserName(bankingId, newName);
            System.out.println("User name updated.");
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private void retrieveAccountDetails() {
        System.out.print("Enter banking ID: ");
        String bankingId = scanner.nextLine();

        Optional<User> userOpt = bankingService.findUserByBankingId(bankingId);
        if (userOpt.isEmpty()) {
            System.out.println("User not found.");
            return;
        }

        User user = userOpt.get();
        System.out.println("User: " + user.getName());
        System.out.println("Balance: " + user.getBalance());

        // show last transactions
        List<Transaction> txs = bankingService.getTransactionsForUser(bankingId);
        System.out.println("Recent transactions:");
        for (Transaction tx : txs) {
            System.out.println(" - " + tx.getCreatedAt()
                    + " | " + tx.getTransactionType()
                    + " | " + tx.getAmount()
                    + " | balance after: " + tx.getBalanceAfter());
        }
    }

    private void deleteAccount() {
        System.out.print("Enter banking ID: ");
        String bankingId = scanner.nextLine();

        try {
            bankingService.deleteUser(bankingId);
            System.out.println("Account deleted.");
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}
