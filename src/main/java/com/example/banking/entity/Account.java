package com.example.banking.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "accounts")
public class Account {

    @Id
    private String id;

    @NotBlank(message = "Holder name is required")
    @Size(max = 100, message = "Holder name must be 100 characters or less")
    @Column(nullable = false, length = 100)
    private String holderName;

    @Min(value = 0, message = "Balance must be 0 or greater")
    private double balance;

    @NotBlank(message = "Account type is required")
    private String type;

    public Account() {}

    public Account(String id, String holderName, double balance, String type) {
        this.id = id;
        this.holderName = holderName;
        this.balance = balance;
        this.type = type;
    }

    public String getId()           { return id; }
    public String getHolderName()   { return holderName; }
    public double getBalance()      { return balance; }
    public String getType()         { return type; }

    public void setId(String id)            { this.id = id; }
    public void setHolderName(String n)     { this.holderName = n; }
    public void setBalance(double b)        { this.balance = b; }
    public void setType(String t)           { this.type = t; }
}
