package com.example.Practise;

class Accounts {
//    Map<String,String> accounts = new HashMap<>();
//    Accounts(){
//        accounts.put("9939120051" , "Ravanaiah@69");
//        accounts.put("8970317695" , "yaswanthB#1");
//        accounts.put("9855504633" , "jbhorse@999");
//    }
    int amount;
    int accountNumber;
    String password;

    public Accounts(int amount, int accountNumber, String password) {
        this.amount = amount;
        this.accountNumber = accountNumber;
        this.password = password;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}
