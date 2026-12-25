import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankAccount account = new BankAccount("1001", "Aung Aung", 1000);

        int choice;

        do {
            System.out.println("\n===== BANK ACCOUNT SYSTEM =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Calculate Interest");
            System.out.println("5. Load Account From File");
            System.out.println("0. Exit");

            System.out.print("Choose option: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    try {
                        System.out.print("Enter deposit amount: ");
                        double amount = Double.parseDouble(sc.nextLine());

                        account.deposit(amount);

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount!");

                    } finally {
                        System.out.println("Transaction Complete");
                    }
                    break;

                case 2:
                    try {
                        System.out.print("Enter withdrawal amount: ");
                        double amount = Double.parseDouble(sc.nextLine());

                        account.withdraw(amount);

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount!");

                    } catch (InsufficientAmountException e) {
                        System.out.println(e.getMessage());

                    } finally {
                        System.out.println("Transaction Complete");
                    }
                    break;

                case 3:
                    account.checkBalance();
                    break;

                case 4:
                    try {
                        System.out.print("Enter amount: ");
                        String input = sc.nextLine();

                        BankAccount.calculateInterest(input);

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number!");

                    } finally {
                        System.out.println("Transaction Complete");
                    }
                    break;

                case 5:
                    try {
                        System.out.print("Enter filename: ");
                        String filename = sc.nextLine();

                        account.loadAccountFromFile(filename);

                    } catch (IOException e) {
                        System.out.println("File not found!");

                    } finally {
                        System.out.println("Transaction Complete");
                    }
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}
