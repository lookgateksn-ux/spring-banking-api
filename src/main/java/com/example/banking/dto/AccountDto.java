package com.example.banking.dto;

public class AccountDto {
    private String id;
    private String holderName;
    private double balance;
    private String type;

    public AccountDto() {}

    public AccountDto(String id, String holderName, double balance, String type) {
        this.id = id;
        this.holderName = holderName;
        this.balance = balance;
        this.type = type;
    }

    public String getId()          { return id; }
    public String getHolderName()  { return holderName; }
    public double getBalance()     { return balance; }
    public String getType()        { return type; }
    public void setId(String id)               { this.id = id; }
    public void setHolderName(String n)        { this.holderName = n; }
    public void setBalance(double b)           { this.balance = b; }
    public void setType(String t)              { this.type = t; }
}
