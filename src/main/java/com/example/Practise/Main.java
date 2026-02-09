package com.example.Practise;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        System.out.println(" ----------------WELCOME TO THE ATM------------");

        Scanner sc = new Scanner(System.in);
        SetAccounts setAccounts = new SetAccounts();

        System.out.print("Enter account number: ");
        int accountNumber = sc.nextInt();
        System.out.print("Enter password: ");
        String password = sc.next();

        Accounts account = setAccounts.authenticate(accountNumber, password);
        if (account == null) {
            System.out.println("Invalid account number or password.");
            return;
        }

        ServiceInterface starterMenu = new ServiceImpl(account);
        starterMenu.displayOptions();
    }
}
