package com.example.banking.controller;

import com.example.banking.dao.AccountDao;
import com.example.banking.model.Account;
import com.example.banking.model.Transaction;
import com.example.banking.model.User;
import com.example.banking.service.BankingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Controller
public class WebBankingController {

    private final BankingService bankingService;
    private final AccountDao accountDao;

    public WebBankingController(BankingService bankingService,
                                AccountDao accountDao) {
        this.bankingService = bankingService;
        this.accountDao = accountDao;
    }

    // ---- REGISTER ----

    @GetMapping("/register")
    public String showRegisterForm() {
        return "register";
    }

    @PostMapping("/register")
    public String handleRegister(@RequestParam String username,
                                 @RequestParam String password,
                                 Model model) {

        // Block duplicate usernames in code
        Optional<Account> existing = accountDao.findAccountByName(username);
        if (existing.isPresent()) {
            model.addAttribute("error", "Username already exists");
            return "register";
        }

        // Create Account (login credentials)
        Account account = new Account(username, password, "ROLE_USER");
        accountDao.saveAccount(account);

        // Create User (banking profile)
        String uuid = UUID.randomUUID().toString();
        String bankingId = UUID.randomUUID().toString();

        User user = new User(
                uuid,
                account,
                username,
                bankingId,
                BigDecimal.ZERO,
                LocalDateTime.now()
        );
        accountDao.saveUser(user);

        model.addAttribute("success", "Account created. You can now log in.");
        return "register";
    }

    // ---- LOGIN ----

    @GetMapping("/")
    public String showLoginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String handleLogin(@RequestParam String username,
                              @RequestParam String password,
                              Model model) {

        return bankingService.findUserByUsername(username)
                .map(user -> {
                    if (!bankingService.checkPassword(user, password)) {
                        model.addAttribute("error", "Invalid username or password");
                        return "login";
                    }
                    model.addAttribute("user", user);
                    return "account";
                })
                .orElseGet(() -> {
                    model.addAttribute("error", "Invalid username or password");
                    return "login";
                });
    }

    // ---- ACCOUNT DASHBOARD ----

    @GetMapping("/account")
    public String showAccount(@RequestParam("bankingId") String bankingId,
                              Model model) {

        User user = bankingService.findUserByBankingId(bankingId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        model.addAttribute("user", user);
        return "account";
    }

    // ---- DEPOSIT ----

    @PostMapping("/deposit")
    public String handleDeposit(@RequestParam("bankingId") String bankingId,
                                @RequestParam("amount") BigDecimal amount,
                                Model model) {

        String message = "Deposit";
        bankingService.deposit(bankingId, amount, message);

        User user = bankingService.findUserByBankingId(bankingId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        model.addAttribute("user", user);
        model.addAttribute("success", "Deposit successful");
        return "account";
    }

    // ---- TRANSFER ----

    @PostMapping("/transfer")
    public String handleTransfer(@RequestParam("senderBankingId") String senderBankingId,
                                 @RequestParam("receiverAccountId") Long receiverAccountId,
                                 @RequestParam("amount") BigDecimal amount,
                                 Model model) {

        try {
            String message = "Transfer";
            bankingService.transferByAccountNumber(senderBankingId, receiverAccountId, amount, message);
            User user = bankingService.findUserByBankingId(senderBankingId)
                    .orElseThrow(() -> new IllegalArgumentException("User not found"));
            model.addAttribute("user", user);
            model.addAttribute("success", "Transfer successful");
        } catch (IllegalArgumentException ex) {
            User user = bankingService.findUserByBankingId(senderBankingId)
                    .orElseThrow(() -> new IllegalArgumentException("User not found"));
            model.addAttribute("user", user);
            model.addAttribute("error", ex.getMessage());
        }

        return "account";
    }

    // ---- TRANSACTION HISTORY ----

    @GetMapping("/transactions")
    public String showTransactions(@RequestParam("bankingId") String bankingId,
                                   Model model) {

        List<Transaction> txList = bankingService.getTransactionsForUser(bankingId);
        model.addAttribute("transactions", txList);
        model.addAttribute("bankingId", bankingId);
        return "transactions";
    }

    // ---- LOGOUT ----

    @GetMapping("/logout")
    public String logout() {
        return "redirect:/";
    }
}
