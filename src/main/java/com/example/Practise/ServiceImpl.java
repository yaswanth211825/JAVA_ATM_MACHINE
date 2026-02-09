package com.example.Practise;

import java.util.Scanner;

public class ServiceImpl implements ServiceInterface{
    private final Scanner sc = new Scanner(System.in);
    private final Accounts account;

    public ServiceImpl(Accounts account) {
        this.account = account;
    }
    @Override
    public void displayOptions() {
        while (true) {
            System.out.println("Choose Your Option");
            System.out.println("Type 1 : Withdraw");
            System.out.println("Type 2 : Deposit");
            System.out.println("Type 3 : Balance");
            System.out.println("Type 4 : Exit");
            int choice = sc.nextInt();
            switch (choice){
                case 1:
                    System.out.println("Choose the AccountType u want");
                    withDrawOptions();
                    break;
                case 2:
                    System.out.println("Choose the AccountType u want");
                    depositOptions();
                    break;
                case 3:
                    System.out.println("Choose the AccountType u want");
                    checkBalance();
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM.");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    @Override
    public void withDrawOptions() {
        System.out.println("Type 1 : Savings");
        System.out.println("Type 2 : Current");
        int accountChoice = sc.nextInt();
        System.out.println("Enter Amount to withdraw");
        int amount = sc.nextInt();
        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }
        if (amount > account.getAmount()) {
            System.out.println("Insufficient balance.");
            return;
        }
        account.setAmount(account.getAmount() - amount);
        System.out.println("Withdraw successful. New balance: " + account.getAmount());

    }
    @Override
    public void depositOptions() {
        System.out.println("Type 1 : Savings");
        System.out.println("Type 2 : Current");
        int accountChoice = sc.nextInt();
        System.out.println("Enter Amount to deposit");
        int amount = sc.nextInt();
        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }
        account.setAmount(account.getAmount() + amount);
        System.out.println("Deposit successful. New balance: " + account.getAmount());
    }

    @Override
    public int checkBalance() {
        int balance = account.getAmount();
        System.out.println("Current balance: " + balance);
        return balance;
    }
}
