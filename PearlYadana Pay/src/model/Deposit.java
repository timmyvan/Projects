package model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Deposit {
    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    private String accountNumber;
    private double amount;

    public Deposit(String accountNumber, double amount) {
        this.accountNumber = accountNumber;
        this.amount = amount;
    }

    public LocalDateTime getDate() {
        return LocalDateTime.now();
    }
}
