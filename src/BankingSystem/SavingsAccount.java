package BankingSystem;

import java.util.ArrayList;

public class SavingsAccount extends Account {


    SavingsAccount(int id, double balance, String accountName, String accountType, ArrayList<Transaction> transactions){
        super(id, balance, accountName, accountType, transactions);
    }


}
