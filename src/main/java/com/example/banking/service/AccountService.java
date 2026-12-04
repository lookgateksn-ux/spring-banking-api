package com.example.banking.service;

import com.example.banking.entity.Account;
import com.example.banking.exception.AccountNotFoundException;
import com.example.banking.repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService {

    private final AccountRepository repo;

    public AccountService(AccountRepository repo) {
        this.repo = repo;
    }

    public List<Account> getAll() {
        return repo.findAll();
    }

    public Account getById(String id) {
        return repo.findById(id)
                .orElseThrow(() -> new AccountNotFoundException(id));
    }

    public Account create(Account account) {
        return repo.save(account);
    }

    public void delete(String id) {
        if (!repo.existsById(id)) {
            throw new AccountNotFoundException(id);
        }
        repo.deleteById(id);
    }

    public List<Account> getByType(String type) {
        return repo.findByType(type);
    }
}
