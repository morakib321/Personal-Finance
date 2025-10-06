package BankingSystem;

import java.util.Scanner;
import java.util.*;

public class Transaction implements Expense, Income, Transfer, Buy {

    //Variables
    private double amount; //amount of transaction
    private int id;
    private String typeOfTransaction; // example: Expense income...
    private java.util.Date dateOfTransaction; //When did the transaction happen
    private Category category; //The category to which this transaction happen
    private String note;
    private User user;

    //constructor
    Transaction() {
        this.user = user;
    }

    //Constructor for income and transfer
    public Transaction(int id, String typeOfTransaction, double amount, java.util.Date dateOfTransaction, String note) {
        this.id = id;
        this.typeOfTransaction = typeOfTransaction;
        this.amount = amount;
        this.dateOfTransaction = dateOfTransaction;
        this.note = note;
    }

    //Constructor for expense
    public Transaction(int id, String typeOfTransaction, double amount, java.util.Date dateOfTransaction, Category category, String note) {
        this.id = id;
        this.typeOfTransaction = typeOfTransaction;
        this.amount = amount;
        this.dateOfTransaction = dateOfTransaction;
        this.category = category;
        this.note = note;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTypeOfTransaction() {
        return typeOfTransaction;
    }

    public void setTypeOfTransaction(String typeOfTransaction) {
        this.typeOfTransaction = typeOfTransaction;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Date getDateOfTransaction() {
        return dateOfTransaction;
    }

    public void setDateOfTransaction(Date dateOfTransaction) {
        this.dateOfTransaction = dateOfTransaction;
    }

    public void newTransaction(User user) {
        Scanner input = new Scanner(System.in);
        System.out.println("\n\n------------------------------------------------------------");
        System.out.println("Log new transaction");
        System.out.println("------------------------------------------------------------");
        //Prompt user to choose Transaction Type, and store it in transactionType
        System.out.println("""
                           Choose a Transaction Type
                           (I) Income
                           (E) Expense
                           (B) Buy
                           (T) Transfer 
                           """);
        System.out.print("Select: ");
        char transactionType = input.next().toLowerCase().charAt(0);

        switch (transactionType) {
            case 'i':
                incomeTransaction(user); //Calling the method
                break;
            case 'e':
                expenseTransaction(user);//Calling the method
                break;
            case 'b':
                buyingTransaction(user); //Calling the method
                break;
            case 't':
                transferTransaction(user); //Calling the method
                break;
            default:
                System.out.println("\n\t!--- Invalid transaction type. Try again! ---!\n");

        }

    }

    //Listing only Current account
    public void listingCurrentAccount(User user) {
        if (!user.getUserAccounts().isEmpty()) {// call the getUserAccounts ArrayList from the User class and check for available accounts
            for (int i = 0; i < user.getUserAccounts().size(); i++) {//iterate through all accounts/elements in the ArrayList
                //If the account is an instance of CurrentAccount
                if (user.getUserAccounts().get(i) instanceof CurrentAccount) {
                    //Assing the name of the account
                    String accountName = user.getUserAccounts().get(i).getAccountName();
                    //Assing the type of the account
                    String accountType = user.getUserAccounts().get(i).getAccountType();
                    System.out.println((char) ('A' + i) + ". " + accountName + " [" + accountType + "]");//prints the account details
                }
            }
        }
    }

    //Listing Current and Investment accounts
    public void listingCurrentAndInvestmentsAccount(User user) {
        if (!user.getUserAccounts().isEmpty()) {// call the getUserAccounts ArrayList from the User class and check for available accounts
            for (int i = 0; i < user.getUserAccounts().size(); i++) {//iterate through all accounts/elements in the ArrayList
                //If the account is an instance of CurrentAccount
                if (user.getUserAccounts().get(i) instanceof CurrentAccount || user.getUserAccounts().get(i) instanceof InvestmentsAccount) {
                    //Assing the name of the account
                    String accountName = user.getUserAccounts().get(i).getAccountName();
                    //Assing the type of the account
                    String accountType = user.getUserAccounts().get(i).getAccountType();
                    System.out.println((char) ('A' + i) + ". " + accountName + " [" + accountType + "]");//prints the account details
                }
            }
        }
    }

    //Lisitng only Investment account
    public boolean listingInvestmentsAccount(User user) {
        boolean found = false;
        if (!user.getUserAccounts().isEmpty()) {// call the getUserAccounts ArrayList from the User class and check for available accounts
            for (int i = 0; i < user.getUserAccounts().size(); i++) {//iterate through all accounts/elements in the ArrayList
                //If the account is an instance of CurrentAccount
                if (user.getUserAccounts().get(i) instanceof InvestmentsAccount) {
                    //Assing the name of the account
                    String accountName = user.getUserAccounts().get(i).getAccountName();
                    //Assing the type of the account
                    String accountType = user.getUserAccounts().get(i).getAccountType();
                    System.out.println((char) ('A' + i) + ". " + accountName + " [" + accountType + "]");//prints the account details
                    found = true;
                }
            }
        }
        return found;

    }

    //Listing all accounts
    public static void listingAllAccounts(User user) {
        if (!user.getUserAccounts().isEmpty()) {// call the getUserAccounts ArrayList from the User class and check for available accounts
            for (int i = 0; i < user.getUserAccounts().size(); i++) {//iterate through all accounts/elements in the ArrayList
                if (!(user.getUserAccounts().get(i) instanceof EmergencyFundsAccount)) {
                    String accountName = user.getUserAccounts().get(i).getAccountName();//Assign the account name from the list of user accounts
                    String accountType = user.getUserAccounts().get(i).getAccountType();//Assing the acocunt type from the list of user accounts
                    System.out.println((char) ('A' + i) + ". " + accountName + " [" + accountType + "]");//prints the account details
                }
            }
        }
    }

    @Override
    public void incomeTransaction(User user) {
        //Scanner to get user input
        Scanner input = new Scanner(System.in);
        //Declaring and initializng a boolean 
        boolean repeat = false;

        do {
            System.out.println("\n------------------------------------------------------------");
            System.out.println("Income transaction");
            System.out.println("------------------------------------------------------------");

            listingCurrentAndInvestmentsAccount(user);

            System.out.print("Select: ");
            //The user chooses which account to do the transaction
            char userInputAccount = input.next().toUpperCase().charAt(0);

            //Chekcing if the input of the user is correct
            boolean condition = (userInputAccount >= 'A' && userInputAccount <= 'Z') && ((userInputAccount - 'A') < user.getUserAccounts().size()) && ((user.getUserAccounts().get(userInputAccount - 'A') instanceof CurrentAccount) || (user.getUserAccounts().get(userInputAccount - 'A') instanceof InvestmentsAccount));
            if (condition) {
                //Getting the account
                Account chosenAccount = user.getUserAccounts().get(userInputAccount - 'A');

                int transactionID = 0;
                repeat = true;

                while (repeat) {
                    repeat = false;
                    transactionID = (int) (Math.random() * 9000) + 1000;
                    //Loop iterates on each trasnaction of the chosen user account
                    for (int i = 0; i < chosenAccount.getTransactions().size(); i++) {
                        //Tp check if any transaction ID from the list is the same as the generated one
                        if (chosenAccount.getTransactions().get(i).getId() == transactionID) {
                            repeat = true; //There is another transaction that has the same generated ID
                            break;
                        }
                    }
                }

                double incomeAmount = 0;

                do {
                    try {
                        System.out.print("Specify the amount of income: AED  ");
                        incomeAmount = input.nextDouble();
                        //If the amount of income is less than or equal to 0
                        if (incomeAmount <= 0) {
                            //Trhwo a custom exception
                            throw new NegativeValueException("");
                        }
                        //If nothing is thrown, then the loop will not repeat
                        repeat = false;
                    } catch (InputMismatchException ex) {
                        System.out.println("\n\t!--- Exception: You must input a number ---!\n");
                        input.next();//To clear the user input
                        repeat = true;//To repeat the loop
                    } catch (NegativeValueException ex) {
                        System.out.println("\n\t!--- Exception: You must input a positive number ---!\n");
                        repeat = true;//To repeat the loop
                    }
                } while (repeat);

                //Add notes
                System.out.print("Write your transaction note: ");
                input.nextLine();
                String newNote = input.nextLine();

                //Calculating the account new balance
                double accountNewBalance = chosenAccount.getBalance() + incomeAmount;

                //Setting the new balance after transaction
                chosenAccount.setBalance(accountNewBalance);

                //Date of transaction
                java.util.Date transactionDate = new java.util.Date();

                //Creatig the object of transaction that has the necessary information of type of transaction, amount, date, and notes
                Transaction newTransaction = new Transaction(transactionID, "Income", incomeAmount, transactionDate, newNote);
                //Adding the new transaction to the arraylist of transactions of the chosen account
                (chosenAccount).getTransactions().add(newTransaction);

                System.out.println("\n\t!--Successful transaction--!\n\n");
                repeat = false;

            } else {
                System.out.println("\n\t!--You did not choose form the options");
                repeat = true;
            }
        } while (repeat);//End of do-While loop

    }

    //Expense Method
    @Override
    public void expenseTransaction(User user) {
        //Scanner to get user input
        Scanner input = new Scanner(System.in);
        boolean repeat = false;
        do {
            System.out.println("\n------------------------------------------------------------");
            System.out.println("Expense transaction");
            System.out.println("------------------------------------------------------------");
            listingCurrentAccount(user);

            System.out.print("Select: ");
            //The user chooses which account to do the transaction
            char userInputAccount = input.next().toUpperCase().charAt(0);
            //Condition to check if the user chose from the listed accounts
            boolean condition = (userInputAccount >= 'A' && userInputAccount <= 'Z') && ((userInputAccount - 'A') < user.getUserAccounts().size()) && (user.getUserAccounts().get(userInputAccount - 'A') instanceof CurrentAccount);
            if (condition) {

                int transactionID = 0;
                repeat = true;

                while (repeat) {
                    repeat = false;
                    //Generating an ID
                    transactionID = (int) (Math.random() * 9000) + 1000;
                    //For loop i terates on each transaction from the chosen account of the user
                    for (int i = 0; i < user.getUserAccounts().get(userInputAccount - 'A').getTransactions().size(); i++) {
                        //If any ID in the transactions list that is the exact same as the generated ID (repeated IDs)
                        if (user.getUserAccounts().get(userInputAccount - 'A').getTransactions().get(i).getId() == transactionID) {
                            repeat = true; //There is another transaction that has the same generated ID
                            break;
                        }
                    }
                }

                int index = 0;
                boolean foundCategory = false;

                System.out.println("\nChoose a category");
                System.out.println("------------------------------------------------------------");
                //If the categories of the user is not empty
                if (!user.getCategories().isEmpty()) {
                    //boolean variable to state that there are categories available
                    foundCategory = true;
                    //Iterates on each category
                    for (Category categoryName : user.getCategories()) {
                        System.out.println("(" + (char) ('A' + index) + ") " + categoryName.getCategoryName());
                        index++;
                    }
                } else {

                    System.out.println("\n\t!--You do not have any category--!\n");
                    System.out.println("\nDo you want to create a new category (Y/N): ");
                    char userInput = input.next().toUpperCase().charAt(0);

                    switch (userInput) {
                        case 'Y' -> {//If the user chose to create a new category
                            while (user.getCategories().isEmpty()) { //Checking if the categories is actually empty
                                category = new Category(user);//Create a Category object and pass the user so that the created new categories will be actually saved to the user's whole account
                                category.settingBudgetLimit(user);//Calling the method for creating a new category
                            }
                            //A message for the user
                            System.out.println("\n\t!--New category created--!\n");
                            //Listing the categories
                            System.out.println("\nHere are the categories:");
                            System.out.println("------------------------------------------------------------");

                            //For loop iterates to each category and prints them
                            for (Category categoryName : user.getCategories()) {
                                //Each category will have its option, starts from A
                                System.out.println("(" + (char) ('A' + index) + ") " + categoryName.getCategoryName());
                                index++;
                            }
                            foundCategory = true;//Boolean for knowing that there is a category being found
                        }
                        case 'N' -> {
                            repeat = true;
                        }

                    }
                }//End of if-else

                if (repeat) { // If the user chose to not create a category
                    break; //Then we will break form the method and return to the main menu
                }

                //Initialize the Category object
                Category selectedCategory = null;

                do {
                    repeat = false;
                    //If the category was found from the shown ones to the user
                    if (foundCategory) {
                        System.out.print("Choose category of expense: ");
                    }
                    char selectedCategoryOptions = input.next().toUpperCase().charAt(0);
                    //Checking if the selected category is actually from the menu
                    boolean selectedCategoryCondition = (selectedCategoryOptions >= 'A' && selectedCategoryOptions <= 'Z') && ((selectedCategoryOptions - 'A') < user.getCategories().size());
                    //If the selected option of the user was correct
                    if (selectedCategoryCondition) {
                        //Assign selectedCategory to the category that the user chose
                        selectedCategory = user.getCategories().get(selectedCategoryOptions - 'A');
                    } else {
                        System.out.println("\n\t!--Invalid Input: Choose from the provided categories--!\n");
                        repeat = true;//Repeat if the user did not choose
                    }
                } while (repeat);

                //Initialize the expense amount
                double expenseAmount = 0;

                do {
                    try {

                        System.out.print("Specify the amount of expense: AED  ");
                        expenseAmount = input.nextDouble();
                        //If the value is less than or equal to 0
                        if (expenseAmount <= 0) {
                            //throw a custom exception
                            throw new NegativeValueException("");
                        }
                        //if the exception was not thrown, the repeat boolean variable will be zero, meaning the loop will not repeat
                        repeat = false;
                    } catch (InputMismatchException ex) {
                        System.out.println("\n\t!--- Exception: You must input a number ---!\n");
                        input.next();//Clears the taken value
                        repeat = true;//To repeat the loop
                    } catch (NegativeValueException ex) {
                        System.out.println("\n\t!--- Exception: You must input a positive number ---!\n");
                        repeat = true;//To repeat the loop
                    }

                } while (repeat);

                if (expenseAmount > user.getUserAccounts().get(userInputAccount - 'A').getBalance()) {
                    System.out.println("\n\t!--- Insufficient balance from your chosen account ---!\n\n");
                    break;

                }

                //Add notes
                System.out.print("Write your transaction note: ");
                input.nextLine();
                String newNote = input.nextLine();

                //Getting the account
                Account chosenAccount = user.getUserAccounts().get(userInputAccount - 'A');

                //Calculating the account new balance
                double accountNewBalance = user.getUserAccounts().get(userInputAccount - 'A').getBalance() - expenseAmount;

                //Setting the new balance after transaction
                user.getUserAccounts().get(userInputAccount - 'A').setBalance(accountNewBalance);

                //Date of transaction
                java.util.Date transactionDate = new java.util.Date();

                //Creatig the object of transaction that has the necessary information of type of transaction, amount, date, and notes
                Transaction newTransaction = new Transaction(transactionID, "Expense", expenseAmount, transactionDate, selectedCategory, newNote);
                //Adding the new transaction to the arraylist of transactions of the chosen account
                (chosenAccount).getTransactions().add(newTransaction);
                System.out.println("\n\t!--Successful transaction--!\n\n");
//                System.out.println(newTransaction);

            } else {
                System.out.println("\n\t!--You did not choose form the options");
                repeat = true;
            }
        } while (repeat);
    }

    @Override
    public void buyingTransaction(User user) {
        //Scanner to get user input
        Scanner input = new Scanner(System.in);
        boolean repeat = false;
        do {
            System.out.println("\n------------------------------------------------------------");
            System.out.println("Buying transaction");
            System.out.println("------------------------------------------------------------");
            System.out.println("Choose an account for transaction");
            if (!listingInvestmentsAccount(user)) { //If there are no investment accounts
                System.out.println("\n\t!--- There are not investments account ---!\n");
                return;
            }

            System.out.print("Select: ");
            //The user chooses which account to do the transaction
            char userInputAccount = input.next().toUpperCase().charAt(0);
            //Condition to check if the user chose from the listed accounts
            boolean condition = (userInputAccount >= 'A' && userInputAccount <= 'Z') && ((userInputAccount - 'A') < user.getUserAccounts().size()) && (user.getUserAccounts().get(userInputAccount - 'A') instanceof InvestmentsAccount);
            if (condition) {

                int transactionID = 0;
                repeat = true;

                while (repeat) {
                    repeat = false;
                    //Generating an ID
                    transactionID = (int) (Math.random() * 9000) + 1000;
                    //For loop i terates on each transaction from the chosen account of the user
                    for (int i = 0; i < user.getUserAccounts().get(userInputAccount - 'A').getTransactions().size(); i++) {
                        //If any ID in the transactions list that is the exact same as the generated ID (repeated IDs)
                        if (user.getUserAccounts().get(userInputAccount - 'A').getTransactions().get(i).getId() == transactionID) {
                            repeat = true; //There is another transaction that has the same generated ID
                            break;
                        }
                    }
                }

                int index = 0;
                boolean foundCategory = false;

                System.out.println("\nChoose a category");
                System.out.println("------------------------------------------------------------");
                //If the categories of the user is not empty
                if (!user.getCategories().isEmpty()) {
                    //boolean variable to state that there are categories available
                    foundCategory = true;
                    //Iterates on each category
                    for (Category categoryName : user.getCategories()) {
                        System.out.println("(" + (char) ('A' + index) + ") " + categoryName.getCategoryName());
                        index++;
                    }
                } else {

                    System.out.println("\n\t!--You do not have any category--!\n");
                    System.out.println("\nDo you want to create a new category (Y/N): ");
                    char userInput = input.next().toUpperCase().charAt(0);

                    switch (userInput) {
                        case 'Y' -> {//If the user chose to create a new category
                            while (user.getCategories().isEmpty()) { //Checking if the categories is actually empty
                                category = new Category(user);//Create a Category object and pass the user so that the created new categories will be actually saved to the user's whole account
                                category.settingBudgetLimit(user);//Calling the method for creating a new category
                            }
                            //A message for the user
                            System.out.println("\n\t!--New category created--!\n");
                            //Listing the categories
                            System.out.println("\nHere are the categories:");
                            System.out.println("------------------------------------------------------------");

                            //For loop iterates to each category and prints them
                            for (Category categoryName : user.getCategories()) {
                                //Each category will have its option, starts from A
                                System.out.println("(" + (char) ('A' + index) + ") " + categoryName.getCategoryName());
                                index++;
                            }
                            foundCategory = true;//Boolean for knowing that there is a category being found
                        }
                        case 'N' -> {
                            repeat = true;
                        }

                    }
                }//End of if-else

                if (repeat) { // If the user chose to not create a category
                    break; //Then we will break form the method and return to the main menu
                }

                //Initialize the Category object
                Category selectedCategory = null;

                do {
                    repeat = false;
                    //If the category was found from the shown ones to the user
                    if (foundCategory) {
                        System.out.print("Choose category of buying: ");

                    }
                    char selectedCategoryOptions = input.next().toUpperCase().charAt(0);
                    //Checking if the selected category is actually from the menu
                    boolean selectedCategoryCondition = (selectedCategoryOptions >= 'A' && selectedCategoryOptions <= 'Z') && ((selectedCategoryOptions - 'A') < user.getCategories().size());
                    //If the selected option of the user was correct
                    if (selectedCategoryCondition) {
                        //Assign selectedCategory to the category that the user chose
                        selectedCategory = user.getCategories().get(selectedCategoryOptions - 'A');
                    } else {
                        System.out.println("\n\t!--Invalid Input: Choose from the provided categories--!\n");
                        repeat = true;//Repeat if the user did not choose
                    }
                } while (repeat);

                //Initialize the buying amount
                double buyingAmount = 0;

                do {
                    try {

                        System.out.print("Specify the amount of buying: AED  ");
                        buyingAmount = input.nextDouble();
                        //If the value is less than or equal to 0
                        if (buyingAmount <= 0) {
                            //throw a custom exception
                            throw new NegativeValueException("");
                        }
                        //if the exception was not thrown, the repeat boolean variable will be zero, meaning the loop will not repeat
                        repeat = false;
                    } catch (InputMismatchException ex) {
                        System.out.println("\n\t!--- Exception: You must input a number ---!\n");
                        input.next();//Clears the taken value
                        repeat = true;//To repeat the loop
                    } catch (NegativeValueException ex) {
                        System.out.println("\n\t!--- Exception: You must input a positive number ---!\n");
                        repeat = true;//To repeat the loop
                    }

                } while (repeat);

                if (buyingAmount > user.getUserAccounts().get(userInputAccount - 'A').getBalance()) {
                    System.out.println("\n\t!--- Insufficient balance from your chosen account ---!\n\n");
                    break;

                }

                //Add notes
                System.out.print("Write your transaction note: ");
                input.nextLine();
                String newNote = input.nextLine();

                //Getting the account
                Account chosenAccount = user.getUserAccounts().get(userInputAccount - 'A');

                //Calculating the account new balance
                double accountNewBalance = user.getUserAccounts().get(userInputAccount - 'A').getBalance() - buyingAmount;

                //Setting the new balance after transaction
                user.getUserAccounts().get(userInputAccount - 'A').setBalance(accountNewBalance);

                //Date of transaction
                java.util.Date transactionDate = new java.util.Date();

                //Creatig the object of transaction that has the necessary information of type of transaction, amount, date, and notes
                Transaction newTransaction = new Transaction(transactionID, "Buy", buyingAmount, transactionDate, selectedCategory, newNote);
                //Adding the new transaction to the arraylist of transactions of the chosen account
                (chosenAccount).getTransactions().add(newTransaction);
                System.out.println("\n\t!--Successful transaction--!\n\n");
//                System.out.println(newTransaction);

            } else {
                System.out.println("\n\t!--You did not choose form the options");
                repeat = true;
            }
        } while (repeat);
    }

//***** Transfer Method to send money from account to another
    @Override
    public void transferTransaction(User user) {
        //Scanner to take user input
        Scanner input = new Scanner(System.in);
        //to stop do while/control
        boolean repeat;

        //Loop to keep asking user
        do {
            //invalid selection
            repeat = false;
            System.out.println("\n------------------------------------------------------------");
            System.out.println("Transfer Transaction");
            System.out.println("------------------------------------------------------------");
            //To check if the user has accounts or not
            if (user.getUserAccounts().size() == 1) {
                System.out.println("\n\t!--You should have more than one account to transfer--!\n");
                break;
            }

            // Listing all accounts for the user to choose the source account
            System.out.println("Select the source account:");
            System.out.println("------------------------------------------------------------");
            listingAllAccounts(user);
            System.out.print("Select: ");
            char sourceAccountChar = input.next().toUpperCase().charAt(0); //store the index of the selected account and convert it to upperCase
            boolean sourceCondition = (sourceAccountChar >= 'A' && sourceAccountChar <= 'Z') && ((sourceAccountChar - 'A') < user.getUserAccounts().size()); // check for valid characters

            //takes the index of the source account and start transfer transaction 
            if (sourceCondition) {
                do {
                    //select the source account that will transfer money from from the Account objects
                    Account sourceAccount = user.getUserAccounts().get(sourceAccountChar - 'A');

                    //Display all user accounts again for the destination
                    System.out.println("\nSelect the destination account: ");
                    System.out.println("------------------------------------------------------------");

                    if (!user.getUserAccounts().isEmpty()) {// call the getUserAccounts ArrayList from the User class and check for available accounts
                        for (int i = 0; i < user.getUserAccounts().size(); i++) {//iterate through all accounts/elements in the ArrayList
                            //This condition will only print the accounts that were not chosen as a source account from the user
                            if (i != (sourceAccountChar - 'A')) {
                                String accountName = user.getUserAccounts().get(i).getAccountName();
                                String accountType = user.getUserAccounts().get(i).getAccountType();
                                System.out.println((char) ('A' + i) + ". " + accountName + "(" + accountType + ")");//prints the account details
                            }
                        }
                    }
                    System.out.print("Select: ");

                    char destAccountChar = input.next().toUpperCase().charAt(0); //user select the index of the crosponding account and converts it to upperCase
                    boolean destCondition = (destAccountChar >= 'A' && destAccountChar <= 'Z') && ((destAccountChar - 'A') < user.getUserAccounts().size());// check if the selected account is valid

                    //check the destination and source accounts are different
                    if (destCondition) {
                        //Select destination account to send money to
                        Account destAccount = user.getUserAccounts().get(destAccountChar - 'A');

                        //check if the destination account and source account are the same
                        if (sourceAccount == destAccount) {
                            System.out.print("Source and Destination accounts cannot be the same. Try again.");
                            repeat = true; //then repeat the process so user select again
                        } else {
                            double transferAmount = 0;
                            do {
                                try {
                                    System.out.print("Specfiy the transfer amount: AED ");
                                    transferAmount = input.nextDouble();
                                } catch (InputMismatchException ex) {
                                    System.out.println("\n\t!--- You must input a number ---!\n");
                                    input.next();
                                }

                                //check if the transfer amount greater than the source balance
                                if (sourceAccount.getBalance() < transferAmount) {
                                    System.out.println("\n\t!<------- Insufficient funds in the source account! ------->!\n");
                                    repeat = false;
                                    break;// if amount id greater than source balance then repeat the process again    

                                } else {
                                    //Generate ID
                                    int transactionID = 0;
                                    repeat = true;

                                    while (repeat) {
                                        //Initialize the boolean variable
                                        repeat = false;
                                        //Generate the id using random 
                                        transactionID = (int) (Math.random() * 9000) + 1000;
                                        //This loop helps creating a unique ID for each transaction, and since this is transfer, the transaction ID for both destination and source accounts will be the same
                                        //For loop iterates on each transaction for the source account
                                        for (int i = 0; i < sourceAccount.getTransactions().size(); i++) {
                                            //For loop iterates on each transaction for the destination account
                                            for (int j = 0; j < destAccount.getTransactions().size(); j++) {
                                                //if any ID of transaction in the source AND destination account is the same as the one generated
                                                if (sourceAccount.getTransactions().get(i).getId() == transactionID && destAccount.getTransactions().get(i).getId() == transactionID) {
                                                    repeat = true; //Meaning that there is another transaction that has an ID that exists in the transactions list for both of the accounts
                                                    break; //break from the loop
                                                    //if any ID in the transactions of the source OR the destination account is the same as the generated ID    
                                                } else if (sourceAccount.getTransactions().get(i).getId() == transactionID || destAccount.getTransactions().get(i).getId() == transactionID) {
                                                    repeat = true; //Meaning that there is another transaction that has an ID that exists in the transactions list for one of the accounts
                                                    break;
                                                }
                                            }
                                        }
                                    }

                                    //here we deduct the transfer money from the source balance
                                    sourceAccount.setBalance(sourceAccount.getBalance() - transferAmount);
                                    //and add the transfer money to the destination account 
                                    destAccount.setBalance(destAccount.getBalance() + transferAmount);

                                    // Add notes
                                    System.out.print("Write your transaction notes: ");
                                    input.nextLine();
                                    String newNote = input.nextLine();

                                    //Date of transaction
                                    java.util.Date transactionDate = new java.util.Date();

                                    //Creating transaction Objects for the outgoing and incoming transfer transaction
                                    Transaction transferOut = new Transaction(transactionID, "Transfer Out", transferAmount, transactionDate, newNote);
                                    Transaction transferIn = new Transaction(transactionID, "Transfer In", transferAmount, transactionDate, newNote);

                                    //both the transferIn and transferOut are added to Transaction ArrayList
                                    sourceAccount.getTransactions().add(transferOut);
                                    destAccount.getTransactions().add(transferIn);

                                    //display Successful transaction
                                    System.out.println("\n\t!--Successful transaction--!\n\n");
                                    System.out.println("Source Account: " + transferOut);
                                    System.out.println("Destination Account: " + transferIn);
                                }//End of sourceAccount.getBalance() < transferAmount if statement 
                            } while (repeat);
                        }
                        //handling error of invalid destination account		
                    } else {
                        System.out.println("\n\t!--- Invalid destination account selection ---!");
                        repeat = true;
                    }//End of destCondition if statement
                } while (repeat);
            } else {
                System.out.println("\n\t!--- Invalid source account selection ---!");
                repeat = true;
            }
        } while (repeat);//End of do-while loop

    }//End of transfer method

    //toString Method to display out 
    @Override
    public String toString() {
        return "ID: " + id + "\tDate: " + dateOfTransaction + "\tType: " + typeOfTransaction + "\tAmount: " + amount + "AED\tNotes: (" + note + ")\n";
    }

}
