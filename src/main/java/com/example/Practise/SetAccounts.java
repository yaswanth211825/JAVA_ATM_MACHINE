package com.example.Practise;

import java.util.ArrayList;
import java.util.List;

public class SetAccounts {
    private final List<Accounts> accounts = new ArrayList<>();

    public SetAccounts() {
        // Seed accounts (amount, accountNumber, password)
        accounts.add(new Accounts(5000, 855593912, "panda"));
        accounts.add(new Accounts(12000, 778900087, "password"));
        accounts.add(new Accounts(3000, 880800567, "itsitpassword"));
    }

    public Accounts authenticate(int accountNumber, String password) {
        for (Accounts account : accounts) {
            if (account.getAccountNumber() == accountNumber
                    && account.getPassword().equals(password)) {
                return account;
            }
        }
        return null;
    }

    public List<Accounts> getAccounts() {
        return accounts;
    }
}
