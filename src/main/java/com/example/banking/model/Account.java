package com.example.banking.model;

import jakarta.persistence.*;

@Entity
@Table(name = "accounts")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;          // login username

    @Column(nullable = false, length = 255)
    private String password;

    @Column(length = 50)
    private String permission;    // e.g. ROLE_USER, ROLE_ADMIN

    // Constructors
    public Account() { }

    public Account(String name, String password, String permission) {
        this.name = name;
        this.password = password;
        this.permission = permission;
    }

    // Getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getPermission() { return permission; }
    public void setPermission(String permission) { this.permission = permission; }

    @Override
    public String toString() {
        return "Account{id=" + id + ", name='" + name + "', permission='" + permission + "'}";
    }
}
