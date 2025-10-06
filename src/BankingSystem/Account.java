package BankingSystem;

import java.util.ArrayList;

public abstract class Account {

    //Variables
    private int id;
    private String accountName;
    private String accountType;
    private double balance; //The balance in the account
    private ArrayList<Transaction> transactions; //The transactions that happend for the account

    Account(int id, double balance, String accountName, String accountType, ArrayList<Transaction> transactions) {
        this.id = id;
        this.balance = balance;
        this.accountName = accountName;
        this.accountType = accountType;
        this.transactions = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getAccountName() {
        return accountName;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setTransactions(ArrayList<Transaction> transactions) {
        this.transactions = transactions;
    }

    @Override
    public String toString() {
        return "Account ID: "+ id + "Account Name: " + accountName + " \tAccount Type: " + accountType + " \tBalance: " + balance + " \tTransactions: \n" + transactions + "\n\n";
    }
}
