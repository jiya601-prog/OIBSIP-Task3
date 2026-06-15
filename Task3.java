import java.util.ArrayList;
import java.util.Scanner;

public class Task3 {

    static double balance = 10000.0;
    static ArrayList<String> transactions = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int correctPin = 1234;

        System.out.println("===== ATM INTERFACE =====");

        System.out.print("Enter ATM PIN: ");
        int pin = sc.nextInt();

        if (pin != correctPin) {
            System.out.println("Invalid PIN!");
            return;
        }

        System.out.println("Login Successful!");

        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    checkBalance();
                    break;

                case 2:
                    deposit(sc);
                    break;

                case 3:
                    withdraw(sc);
                    break;

                case 4:
                    transactionHistory();
                    break;

                case 5:
                    System.out.println("Thank You for Using ATM!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }

    static void checkBalance() {
        System.out.println("Current Balance: ₹" + balance);
    }

    static void deposit(Scanner sc) {

        System.out.print("Enter Amount to Deposit: ₹");
        double amount = sc.nextDouble();

        if (amount > 0) {
            balance += amount;
            transactions.add("Deposited ₹" + amount);
            System.out.println("Deposit Successful!");
        } else {
            System.out.println("Invalid Amount!");
        }
    }

    static void withdraw(Scanner sc) {

        System.out.print("Enter Amount to Withdraw: ₹");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid Amount!");
        }
        else if (amount > balance) {
            System.out.println("Insufficient Balance!");
        }
        else {
            balance -= amount;
            transactions.add("Withdrawn ₹" + amount);
            System.out.println("Withdrawal Successful!");
        }
    }

    static void transactionHistory() {

        System.out.println("\n===== TRANSACTION HISTORY =====");

        if (transactions.isEmpty()) {
            System.out.println("No Transactions Found!");
            return;
        }

        for (String transaction : transactions) {
            System.out.println(transaction);
        }
    }
}
