package com.example.banking;

import com.example.banking.entity.Account;
import com.example.banking.repository.AccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final AccountRepository repo;

    public DataSeeder(AccountRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {
        repo.saveAll(List.of(
            new Account("ACC-001", "LG",  50000.0, "Savings"),
            new Account("ACC-002", "Mom", 20000.0, "Savings"),
            new Account("ACC-003", "Dad", 80000.0, "Current")
        ));
        System.out.println("✅ Seed data loaded — 3 accounts ready");
    }
}
