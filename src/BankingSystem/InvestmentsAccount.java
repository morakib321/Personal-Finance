package BankingSystem;

import java.util.ArrayList;

public class InvestmentsAccount extends Account{

    InvestmentsAccount (int id, double balance, String accountName, String accountType, ArrayList<Transaction> transactions){
        super(id, balance, accountName, accountType, transactions);
    }

}