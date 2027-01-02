import dao.*;
import dao.impl.*;
import model.*;
import util.DBConnection;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static AccountDAO accountDAO = new AccountDAOImpl();
    static DepositDAO depositDAO = new DepositDAOImpl();
    static WithdrawDAO withdrawDAO = new WithdrawDAOImpl();
    static TransactionDAO transactionDAO = new TransactionDAOImpl();

    public static void main(String[] args) {
        try {
            DBConnection.connect();
            int choice;
            do {
                System.out.println("\n===== PEARL YADANA PAY =====");
                System.out.println("1. Account Register");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Transfer");
                System.out.println("5. Check Account");
                System.out.println("6. Exit");
                System.out.print("Choose option: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1: accountRegister(); break;
                    case 2: deposit(); break;
                    case 3: withdraw(); break;
                    case 4: transfer(); break;
                    case 5: checkAccount(); break;
                    case 6: System.out.println("Goodbye!"); break;
                    default: System.out.println("Invalid choice!");
                }
            } while (choice != 6);
            DBConnection.con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static String input(String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }

    static double inputAmount() {
        double amount = Double.parseDouble(input("Enter Amount: "));
        if (amount <= 0) throw new RuntimeException("Amount must be greater than 0!");
        return amount;
    }

    static void commit() throws Exception {
        DBConnection.con.commit();
        DBConnection.con.setAutoCommit(true);
    }

    static void rollback(String message, Exception e) {
        try {
            DBConnection.con.rollback();
            DBConnection.con.setAutoCommit(true);
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
        System.out.println(message + " Failed: " + e.getMessage());
    }

    public static void accountRegister() {
        try {
            String name = input("Enter Name: ");
            String nrc = input("Enter NRC: ");
            String phoneNo = input("Enter Phone No: ");
            String accountNumber = input("Enter Account Number: ");

            DBConnection.con.setAutoCommit(false);
            accountDAO.accountRegister(name, nrc, phoneNo, accountNumber);
            commit();

            System.out.println("Account Registered Successfully!");
            accountDAO.viewAccount(accountNumber);
        } catch (Exception e) {
            rollback("Account Register", e);
        }
    }

    public static void deposit() {
        try {
            String accountNumber = input("Enter Account Number: ");
            double amount = inputAmount();

            DBConnection.con.setAutoCommit(false);
            accountDAO.addAmount(accountNumber, amount);
            depositDAO.deposit(new Deposit(accountNumber, amount));
            commit();

            System.out.println("Deposit Successfully!");
            accountDAO.viewAccount(accountNumber);
        } catch (Exception e) {
            rollback("Deposit", e);
        }
    }

    public static void withdraw() {
        try {
            String accountNumber = input("Enter Account Number: ");
            double amount = inputAmount();

            DBConnection.con.setAutoCommit(false);
            accountDAO.reduceAmount(accountNumber, amount);
            withdrawDAO.withdraw(new Withdraw(accountNumber, amount));
            commit();

            System.out.println("Withdraw Successfully!");
            accountDAO.viewAccount(accountNumber);
        } catch (Exception e) {
            rollback("Withdraw", e);
        }
    }

    public static void transfer() {
        try {
            String from = input("Enter From Account Number: ");
            String to = input("Enter To Account Number: ");
            if (from.equals(to))
                throw new RuntimeException("From and To account must be different!");
            double amount = inputAmount();

            DBConnection.con.setAutoCommit(false);
            accountDAO.reduceAmount(from, amount);
            accountDAO.addAmount(to, amount);
            transactionDAO.saveTransaction(new Transaction(from, amount, to));
            commit();

            System.out.println("Transfer Successfully!");
            accountDAO.viewAccount(from);
            accountDAO.viewAccount(to);
        } catch (Exception e) {
            rollback("Transfer", e);
        }
    }

    public static void checkAccount() {
        try {
            accountDAO.viewAccount(input("Enter Account Number: "));
        } catch (Exception e) {
            System.out.println("Check Account Failed: " + e.getMessage());
        }
    }
}
