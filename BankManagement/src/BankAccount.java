import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BankAccount {
    String accountNumber;
    String accountHolder;
    double balance;

    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    public void withdraw(double amount) throws InsufficientAmountException {

        if (amount > balance) {
            throw new InsufficientAmountException("Insufficient balance!");
        }

        balance -= amount;
        System.out.println("Withdrawn: " + amount);
    }

    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }

    public void loadAccountFromFile(String filename) throws IOException {

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {

            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        }
    }

    public static void calculateInterest(String input) throws NumberFormatException {

        double amount = Double.parseDouble(input);

        double interest = amount * 0.05;

        System.out.println("Interest: " + interest);
    }
}
