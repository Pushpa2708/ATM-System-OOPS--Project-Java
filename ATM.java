package oops;

import java.util.ArrayList;
import java.util.Scanner;

public class ATM {
    private BankAccount account;
    private ArrayList<Transaction> transactions;

    public ATM(BankAccount account) {
        this.account = account;
        this.transactions = new ArrayList<>();
    }

    public void start() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== ATM Menu =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Transactions");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Balance: " + account.getBalance());
                    break;
                case 2:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = sc.nextDouble();
                    account.deposit(depositAmount);
                    transactions.add(new Transaction("Deposit", depositAmount));
                    break;
                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = sc.nextDouble();
                    account.withdraw(withdrawAmount);
                    transactions.add(new Transaction("Withdraw", withdrawAmount));
                    break;
                case 4:
                    for (Transaction t : transactions) {
                        t.displayTransaction();
                    }
                    break;
                case 5:
                    System.out.println("Thank you for using the ATM!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
