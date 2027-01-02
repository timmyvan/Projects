package model;

import java.time.LocalDateTime;

public class Transaction {
    private String fromAccountNumber;
    private double amount;
    private String toAccountNumber;

    public String getFromAccountNumber() {
        return fromAccountNumber;
    }

    public void setFromAccountNumber(String fromAccountNumber) {
        this.fromAccountNumber = fromAccountNumber;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getToAccountNumber() {
        return toAccountNumber;
    }

    public void setToAccountNumber(String toAccountNumber) {
        this.toAccountNumber = toAccountNumber;
    }

    public Transaction(String fromAccountNumber, double amount,
                       String toAccountNumber) {
        this.fromAccountNumber = fromAccountNumber;
        this.amount = amount;
        this.toAccountNumber = toAccountNumber;
    }
    public LocalDateTime getDate(){
        return LocalDateTime.now();
    }
}
