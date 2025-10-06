package BankingSystem;

import java.util.ArrayList;

public class EmergencyFundsAccount extends Account {

    private ArrayList<Transaction> transactions; //The transactions that happend for the account
    private int timeLine;

    EmergencyFundsAccount(int id, double balance, String accountName, String accountType, ArrayList<Transaction> transactions, int timeLine) {
        super(id, balance, accountName, accountType, transactions);
        this.transactions = new ArrayList<>();
        this.timeLine = timeLine;
    }
    
    public void setTimeline(int timeLine){
        this.timeLine = timeLine;
    }
    public int getTimeLine(){
        return timeLine;
    }

}
