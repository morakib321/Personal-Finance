package BankingSystem;

import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;
import java.util.ArrayList;

public class GenerateFinancialReport {

    public GenerateFinancialReport(User user) {
    }

    public void monthly(Account account) {
        //An array that stores a list of transactions of the same month
        ArrayList<Transaction>[] monthlyTransactionsExpenseOrBuying = new ArrayList[12],
                monthlyTransactionsIncome = new ArrayList[12], monthlyTransactionsTransfer = new ArrayList[12];
        
        //Initializing each arraylist in the arrays... because they are filled with null values by default.. that's why we need to explicitly initialize them
        for (int i = 0; i < 12; i++) {
            monthlyTransactionsExpenseOrBuying[i] = new ArrayList<>();
            monthlyTransactionsIncome[i] = new ArrayList<>();
            monthlyTransactionsTransfer[i] = new ArrayList<>();
        }
        
        for (int i = 0; i < account.getTransactions().size(); i++) {
            Transaction transaction = account.getTransactions().get(i);
            //Initialize a Calender object and get an instance of it
            Calendar transactionDate = Calendar.getInstance();
            //Set the time for transactionDate (Calendar type) to be the date of the transaction 
            transactionDate.setTime(transaction.getDateOfTransaction());
            //Get the month of the transaction
            int monthOfTransaction = transactionDate.get(Calendar.MONTH);
            //get the year of transaction
            int yearOfTransaction = transactionDate.get(Calendar.YEAR);
            //Create a new Calendar instance for currentDate
            Calendar currentDate = Calendar.getInstance();
            //Getting the year
            int currentYear = currentDate.get(Calendar.YEAR);
            //Checking if the year of trasnaction is in the current year
            //AND it is a type of expense or a type of buy (spendings)
            if (yearOfTransaction == currentYear && (transaction.getTypeOfTransaction().equals("Expense")
                    || transaction.getTypeOfTransaction().equals("Buy"))) {
                //To save each transaction of type expense or buying (spendings) to their specific months
                monthlyTransactionsExpenseOrBuying[monthOfTransaction].add(transaction);
            } else if (yearOfTransaction == currentYear && (transaction.getTypeOfTransaction().equals("Income"))) {
                //To save each transaction of type income to their specific months
                monthlyTransactionsIncome[monthOfTransaction].add(transaction);

            } else if (yearOfTransaction == currentYear && (transaction.getTypeOfTransaction().equals("Transfer In") || transaction.getTypeOfTransaction().equals("Transfer Out"))) {
                //To save each transaction of type income to their specific months
                monthlyTransactionsTransfer[monthOfTransaction].add(transaction);

            }

        }

        if (account.getTransactions().isEmpty()) {
            System.out.println("\n!--- No transactions available ---!\n");
            return;
        }

        for (int i = 0; i < monthlyTransactionsExpenseOrBuying.length; i++) {
            //Show the monthly transactions
            System.out.println("\nMonth " + (i + 1) + " >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
            System.out.println("Spending transactions---------------------------------------");
            System.out.println(monthlyTransactionsExpenseOrBuying[i]);

            System.out.println("\nIncome transactions---------------------------------------");
            System.out.println(monthlyTransactionsIncome[i]);

            System.out.println("\nTransfer transactions-------------------------------------");
            System.out.println(monthlyTransactionsTransfer[i]);
        }

        System.out.println("\n");
    }

    public void quarterly(Account account) {
        //Initialization
        double totalIncome = 0;
        double totalSpendings = 0;
        int currentQuarter = 0;
        int transactionQuarter = 0;
        //Getting an instance of Calendar objects for the variables currentCalendar and transactionDate
        Calendar currentCalendar = Calendar.getInstance();
        Calendar transactionDate = Calendar.getInstance();
        //Iteration on each account transaction
        for (int i = 0; i < account.getTransactions().size(); i++) {
            //Assigning the transaction to a variable
            Transaction transaction = account.getTransactions().get(i);
            //Setting the time of the transaction as to its own date
            transactionDate.setTime(transaction.getDateOfTransaction());
            //Calrulating the quarter of the current year
            currentQuarter = (currentCalendar.get(Calendar.MONTH) / 3) + 1;
            //Calculating the quarter of the transaction
            transactionQuarter = (transactionDate.get(Calendar.MONTH) / 3) + 1;
            //getting the year of current and trasnaction dates and check if they are on the same year
            //AND they are on the same quarter
            if (transactionDate.get(Calendar.YEAR) == currentCalendar.get(Calendar.YEAR)
                    && transactionQuarter == currentQuarter) {
                //if the transaction if expense or buying meaning the money was withrawed from their account
                if ((transaction.getTypeOfTransaction().equals("Expense") || transaction.getTypeOfTransaction().equals("Buy"))) {
                    //add it to total spendings
                    totalSpendings += transaction.getAmount();
                    //if it was income money
                } else if ((transaction.getTypeOfTransaction().equals("Income"))) {
                    //add it to total income
                    totalIncome += transaction.getAmount();

                }

            }

        }

        if (account.getTransactions().isEmpty()) {
            System.out.println("\n!--- No transactions available ---!\n");
            return;
        }
        //getting the year of the current date
        int currentYear = currentCalendar.get(Calendar.YEAR);

        //Show total income, expenses, and balance
        double currentBalance = account.getBalance();
        System.out.println("\nQuarterly---------------------------------------------------");
        System.out.println("Year: " + currentYear + ", Quarter: Q" + currentQuarter);
        System.out.println("Total Income: AED " + totalIncome);
        System.out.println("Total Spendings: AED " + totalSpendings);
        System.out.println("Current Balance: AED " + currentBalance);
    }

  public void yearly(Account account) { 
    Date latestTransactionDate = null;

    for (int i = 0; i < account.getTransactions().size(); i++) {
        // assigning the transaction to a variable
        Transaction transaction = account.getTransactions().get(i);
        // checks for the latest transaction if exists
        if (latestTransactionDate == null || transaction.getDateOfTransaction().before(latestTransactionDate)) {
            // keep iterating until it finds the newest transaction
            latestTransactionDate = transaction.getDateOfTransaction();
        }
    }

    // if there were no transactions
    if (latestTransactionDate == null) {
        System.out.println("\n!--- No transactions available ---!\n");
        return;
    }

    // Creating an instance of Calendar
    Calendar calendar = Calendar.getInstance();
    // Getting the current year
    int currentYear = calendar.get(Calendar.YEAR);
    // Creating another Calendar instance
    Calendar latestTransaction = Calendar.getInstance();
    // Which will be set to the date of the latest transaction
    latestTransaction.setTime(latestTransactionDate);
    // getting the year of the latest transaction
    int latestTransactionYear = latestTransaction.get(Calendar.YEAR);

    // array list of all spendings for each year
    ArrayList<Double> eachYearSpending = new ArrayList<>();
    // initialization
    double totalSpendingYearly = 0;
    double totalIncomeYearly = 0;

    // while the current year is greater than or equal to the latest transaction year
    while (currentYear >= latestTransactionYear) {
        // reset spending and income totals for this year
        totalSpendingYearly = 0;
        totalIncomeYearly = 0;

        // iteration on each transaction
        for (int iterations = 0; iterations < account.getTransactions().size(); iterations++) {
            // assigning the transaction
            Transaction transaction = account.getTransactions().get(iterations);
            // getting an instance of Calendar
            Calendar transactionDate = Calendar.getInstance();
            // setting the date of it to be the date of the latest transaction
            transactionDate.setTime(transaction.getDateOfTransaction());
            // getting the year
            int transactionYear = transactionDate.get(Calendar.YEAR);

            // checking if the transaction year is the same as the current year
            if (transactionYear == currentYear) {
                if (transaction.getTypeOfTransaction().equals("Expense") || transaction.getTypeOfTransaction().equals("Buy")) {
                    totalSpendingYearly += transaction.getAmount();
                } else if (transaction.getTypeOfTransaction().equals("Income")) {
                    totalIncomeYearly += transaction.getAmount();
                }
            }
        }

        // Add the total spendings to the array list of spendings
        eachYearSpending.add(totalSpendingYearly);

        // Display the yearly information
        System.out.println("Year " + currentYear + " >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        System.out.println("Total Income: AED " + totalIncomeYearly);
        System.out.println("Total Spendings: AED " + totalSpendingYearly);
        System.out.println("Current Balance: AED " + account.getBalance());
        System.out.println("\n");

        //Decrement the current year to move backward in time
        currentYear--;
    }
}


    public void generateReport(User user) {
        Scanner input = new Scanner(System.in);
        //declaring and initializing
        boolean isChosen;
        char accountTypeChoice;
        do {
            //diplay the user the options 
            System.out.println("\n\nSelect the account type to generate the report");
            System.out.println("------------------------------------------------------------");
            System.out.println("(C) Current Accounts");
            System.out.println("(S) Savings Accounts");
            System.out.println("(I) Investment Accounts");
            System.out.print("Select: ");

            accountTypeChoice = input.next().toUpperCase().charAt(0);
            isChosen = accountTypeChoice != 'C' && accountTypeChoice != 'S' && accountTypeChoice != 'I';
            if (isChosen) {
                System.out.println("\n\t!--- You should choose from the options ---!\n");
            }

        } while (isChosen);
        // Ask for report type
        char reportTypeChoice;
        do {
            System.out.println("\nSelect the report type");
            System.out.println("------------------------------------------------------------");
            System.out.println("(M) Monthly Report");
            System.out.println("(Q) Quarterly Report");
            System.out.println("(Y) Yearly Report");
            System.out.print("Select: ");

            reportTypeChoice = input.next().toUpperCase().charAt(0);
            isChosen = reportTypeChoice != 'Q' && reportTypeChoice != 'M' && reportTypeChoice != 'Y';
            if (isChosen) {
                System.out.println("\n\t!--- You should choose from the options ---!\n");
            }
        } while (isChosen);

        //Filter and generate report for the selected account type
        //We will iterate on each account of the user
        boolean accountsFound = false;
        for (Account account : user.getUserAccounts()) {
            //Check if the account that is being iterated is the same type of the user choice for account types
            if (isSelectedAccountType(account, accountTypeChoice)) {
                //If true, the following will be generated
                System.out.println("\n\nGenerating report for account: " + account.getAccountName());
                System.out.println("------------------------------------------------------------");
              
                switch (reportTypeChoice) {
                    case 'M' -> {
                        monthly(account);
                    }
                    case 'Q' -> {
                        quarterly(account);
                    }
                    case 'Y' -> {
                        yearly(account);
                    }

                }
                accountsFound = true;
            } 
        }
        
        if(!accountsFound){
            System.out.println("\n\t!--- Account type does not exist ---!\n");
        }
    }
//method to check if the user selected from the options
    private boolean isSelectedAccountType(Account account, char accountTypeChoice) {
        return (account instanceof CurrentAccount && accountTypeChoice == 'C')
                || (account instanceof SavingsAccount && accountTypeChoice == 'S')
                || (account instanceof InvestmentsAccount && accountTypeChoice == 'I');
    }

}
