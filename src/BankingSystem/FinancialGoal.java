package BankingSystem;

import java.util.*;
//So we have the libraries Calnedar and Date

public class FinancialGoal {

    String goalName;
    double desiredGoal;
    double currentBudget;
    boolean isAchieved;
    static ArrayList<FinancialGoal> goals = new ArrayList<>();

    public void setGoalName(String goalName) {
        this.goalName = goalName;
    }

    public void setDesiredGoal(double desiredGoal) {
        this.desiredGoal = desiredGoal;
    }

    public void setCurrentBudget(double currentBudget) {
        this.currentBudget = currentBudget;
    }

    public void setIsAchieved(boolean isAchieved) {
        this.isAchieved = isAchieved;
    }

    public static void setGoals(ArrayList<FinancialGoal> goals) {
        FinancialGoal.goals = goals;
    }

    public String getGoalName() {
        return goalName;
    }

    public double getDesiredGoal() {
        return desiredGoal;
    }

    public double getCurrentBudget() {
        return currentBudget;
    }

    public boolean isIsAchieved() {
        return isAchieved;
    }

    public static ArrayList<FinancialGoal> getGoals() {
        return goals;
    }

    public FinancialGoal(String goalName, double desiredGoal, double currentBudget, boolean isAchieved) {
        this.goalName = goalName;
        this.desiredGoal = desiredGoal;
        this.currentBudget = currentBudget;
        this.isAchieved = isAchieved;
    }

    public static void timeFrame() {
        System.out.print("""
                           \n---------------------------------------------------------
                           Choose the time frame of tracking your financial progress:
                           (C) Currently
                           (W) Weekly
                           (M) Monthly
                           (Y) Yearly
                           """);
    }

    public static double totalAmountCurrently(String transactionType, Account userChosenAccount) {
        double sum = 0;

        for (int i = 0; i < userChosenAccount.getTransactions().size(); i++) {
            //Getting each transaction from the user chosen account
            Transaction userCurrentAccountTransaction = userChosenAccount.getTransactions().get(i);
            //Getting the amount of each transaction
            double userCurrentAccountTransactionAmount = userCurrentAccountTransaction.getAmount();
            //Getting the date of the transaction
            Date userCurrentTransactionDate = userCurrentAccountTransaction.getDateOfTransaction();

            //Checking if the transaction is Expense, meaning that the user made a transaction of spending money
            //And checking if the date of transaction was also today
            if ((userCurrentAccountTransaction.getTypeOfTransaction().equals(transactionType) || userCurrentAccountTransaction.getTypeOfTransaction().equals("Buy")) && isCurrentDate(userCurrentTransactionDate)) {
                //If the type of transaction was Expense, AND the transaction happened today, the amount will be added to "sum"
                //And the total of expenses will be assigned to "sum"
                sum += userCurrentAccountTransactionAmount;
            }
        }
        return sum;
    }

    public static boolean isCurrentDate(Date transactionDate) {
        //Creating a Calendar object of the current date
        Calendar todayDate = Calendar.getInstance();
        //Creating another Calendar object...
        Calendar transactionCalendar = Calendar.getInstance();
        //Then setting this Calendar object to have the same date as the date of the transaction 
        transactionCalendar.setTime(transactionDate);
        //Creating a boolean variable that would be true if the year, month and day of the transaction is the same as today's
        boolean isCurrentDate = (todayDate.get(Calendar.YEAR) == transactionCalendar.get(Calendar.YEAR)
                && todayDate.get(Calendar.MONTH) == transactionCalendar.get(Calendar.MONTH)
                && todayDate.get(Calendar.DAY_OF_MONTH) == transactionCalendar.get(Calendar.DAY_OF_MONTH));
        //return the boolean value
        return isCurrentDate;
    }

    public static void trackProgress(User user) {
        //Creating a Scanner object
        Scanner input = new Scanner(System.in);
        //Printing out the title for the user
        System.out.println("\n\nYou chose to track progress towards budget goals and financial objectives");

        boolean repeat = false;
        do {
            System.out.println("--------------------------------------------------------------------------");

            System.out.println("Choose an account to track your financial progress");
            Transaction.listingAllAccounts(user);
            //Prompting the user to select the desired account
            System.out.print("Select: ");
            //Taking the user input of choice
            char userInputAccount = input.next().toUpperCase().charAt(0);
            //Chekcing if the input of the user is correct
            boolean condition = (userInputAccount >= 'A' && userInputAccount <= 'Z') && ((userInputAccount - 'A') < user.getUserAccounts().size());
            if (condition) {

                Account userChosenAccount = user.getUserAccounts().get(userInputAccount - 'A');

                char chosenTimeFrame;
                boolean isNotChosen;
                boolean onlyForSavings;
                boolean exit;
                do {
                    //To show the time frames (daily, weekly, monthy, yearly...) and let the user choose one
                    if (!(userChosenAccount instanceof SavingsAccount)) {
                        timeFrame();
                    }

                    if (userChosenAccount instanceof SavingsAccount) {
                        System.out.println("\nYou chose a savings account");
                        System.out.println("-----------------------------------------");

                        System.out.println("(G) Savings goals");
                    }
                    System.out.println("(E) Exit from here");
                    System.out.print("Select: ");
                    chosenTimeFrame = input.next().toUpperCase().charAt(0);
                    isNotChosen = chosenTimeFrame != 'C' && chosenTimeFrame != 'W' && chosenTimeFrame != 'M' && chosenTimeFrame != 'Y';
                    onlyForSavings = chosenTimeFrame != 'G';
                    exit = chosenTimeFrame == 'E';

                    if (userChosenAccount instanceof SavingsAccount && !onlyForSavings) {
                        //If the user chose G for savings goals
                        savingsGoal(userChosenAccount);
                        break;
                    }
                    if (isNotChosen && !exit) {
                        System.out.println("\n\t!-- You must choose from the options --!\n");
                    }
                    if (exit) {
                        System.out.println("\n\n");
                        break;
                    }
                } while (isNotChosen && onlyForSavings);
                //there should be a condition if they did not choose from the dislayed time frames
                if (userChosenAccount instanceof CurrentAccount) {

                    switch (chosenTimeFrame) {
                        case 'C' -> {
                            //Show also the amount of income the user got
                            currentlyExpense(userChosenAccount, "Current account spendings currently");
                        }
                        case 'W' -> {
                            weeklyExpense(userChosenAccount, "Current account spendings weekly");
                        }

                        case 'M' -> {
                            monthlyExpense(userChosenAccount, "Current account spendings monthly");
                        }

                        case 'Y' -> {
                            yearlyExpense(userChosenAccount, "Current account spendings yearly");
                        }
                    }

                } else if (userChosenAccount instanceof InvestmentsAccount) {
                    switch (chosenTimeFrame) {
                        case 'C' -> {
                            //Show also the amount of income the user got
                            currentlyExpense(userChosenAccount, "Investments account spendings currently");
                        }
                        case 'W' -> {
                            weeklyExpense(userChosenAccount, "Investments account spendings weekly");
                        }

                        case 'M' -> {
                            monthlyExpense(userChosenAccount, "Investments account spendings monthly");
                        }

                        case 'Y' -> {
                            yearlyExpense(userChosenAccount, "Investments account spendings yearly");
                        }
                    }

                    System.out.println("\n\t!------------ Notification on tracking your investments account growth ------------!\n");

                    double totalIncome = 0;

                    for (int i = 0; i < userChosenAccount.getTransactions().size(); i++) {
                        Transaction transaction = userChosenAccount.getTransactions().get(i);

                        if (transaction.getTypeOfTransaction().equals("Income")) {
                            totalIncome += transaction.getAmount();
                        }
                    }
                    //Calculating how much the current account balance for investment has grown beyond the total income received
                    double growth = userChosenAccount.getBalance() - totalIncome;

                    System.out.println("Total income from all transactions: " + totalIncome);
                    System.out.println("Current investment account balance: " + userChosenAccount.getBalance());
                    System.out.println("Total growth: " + growth);
                    System.out.println("-------------------------------------------------------------\n\n");
                }
                repeat = false;
            } else {
                repeat = true;
                System.out.println("\n\t!--- Invalid: You did not choose from the options ---!\n");
            }
        } while (repeat);
    }

    public static void savingsGoal(Account userChosenAccount) {
        Scanner input = new Scanner(System.in);
        boolean repeat = false;
        System.out.println("\nWould you like to create a new or update a savings goal?");

        System.out.print("""
                                        ------------------------------------------------------------
                                       (C) Create a new savings goal
                                       (U) Update a savings goal
                                       (I) Check your savings goals
                                       (E) Exit from here 
                                       Select: """);
        char selectOption = input.next().toUpperCase().charAt(0);

        switch (selectOption) {
            case 'C' -> {
                System.out.println("\nGive a name to your goal (e.g. Travel Money)");
                System.out.println("------------------------------------------------------------");
                System.out.print("Name: ");
                input.nextLine();
                String userGoalName = input.nextLine();
                double userTargetAmount = 0;
                do {
                    repeat = false;
                    try {
                        System.out.print("Target amount: ");
                        userTargetAmount = input.nextDouble();
                        if (userTargetAmount <= 0) {
                            throw new NegativeValueException("");
                        }
                    } catch (InputMismatchException ex) {
                        System.out.println("\n\t!--- You must input a number ---!\n");
                        input.next();
                        repeat = true;
                        //To catch the custom exception
                    } catch (NegativeValueException ex) {
                        System.out.println("\n\t!--- You must input a positive number ---!\n");
                        repeat = true;
                    }
                } while (repeat);

                boolean userGoalAchieved = false;
                //if the target amount is being achieved... the balance is more than the target
                if (userChosenAccount.getBalance() >= userTargetAmount) {
                    System.out.println("Congratulations! You have achieved your savings goal!\n\n");
                    userGoalAchieved = true;//achieve to true
                } else {
                    //else... they did not achiece
                    System.out.println("Sorry... You did not achieve your goal :<\n");
                }

                FinancialGoal newGoal = new FinancialGoal(userGoalName, userTargetAmount, userChosenAccount.getBalance(), userGoalAchieved);
                goals.add(newGoal);
            }
            case 'U' -> {

                if (goals.isEmpty()) {
                    System.out.println("\n\t!--- You do not have any goals to update ---!\n");
                    break;
                }

                System.out.println("\nList of goals");
                System.out.println("------------------------------------------------------------");
                for (int i = 0; i < goals.size(); i++) {
                    System.out.println("(" + (char) ('A' + i) + ") Goal Name: " + goals.get(i).getGoalName());
                }

                System.out.print("Choose a goal to update: ");
                char selectGoal = input.next().toUpperCase().charAt(0);

                boolean isGoalFound = ((selectGoal - 'A') < goals.size()) && (selectGoal >= 'A' && selectGoal <= 'Z');

                do {
                    if (isGoalFound) {
                        FinancialGoal chosenGoal = goals.get(selectGoal - 'A');
                        System.out.print("""
                                                   \nWhat do you want to update?
                                                   ------------------------------------------------------------
                                                   (N) Goal name
                                                   (G) Goal amount
                                                   Select: """);
                        char selectToUpdate = input.next().toUpperCase().charAt(0);

                        switch (selectToUpdate) {
                            case 'N' -> {
                                System.out.println("\nSet the new goal name for " + chosenGoal.getGoalName());
                                System.out.println("------------------------------------------------------------");
                                System.out.print("Name: ");
                                input.nextLine();
                                String newGoalName = input.nextLine();
                                chosenGoal.setGoalName(newGoalName);

                                System.out.println("\nWould you like to update another attribute?");
                                System.out.println("------------------------------------------------------------");
                                System.out.println("(Y) Yes\n(N) No");
                                System.out.print("Select: ");
                                char anotherUpdate = input.next().toUpperCase().charAt(0);
                                switch (anotherUpdate) {
                                    case 'Y' -> {
                                        repeat = true;
                                    }
                                    case 'N' -> {
                                        repeat = false;
                                    }
                                    default -> {
                                        System.out.println("\n\tWe hope you reach your goal!\n");
                                    }

                                }

                            }
                            case 'G' -> {
                                double newGoalAmount = 0;
                                do {
                                    repeat = false;
                                    try {
                                        //Displaying
                                        System.out.println("\nSet the new goal amount for " + chosenGoal.getGoalName());
                                        System.out.println("------------------------------------------------------------");
                                        System.out.print("Goal amount: ");
                                        newGoalAmount = input.nextDouble();
                                        //if the amount is less than or = to zero we throw a usotm exception
                                        if (newGoalAmount <= 0) {
                                            throw new NegativeValueException("");
                                        }
                                        //handling the exception of not putting a value
                                    } catch (InputMismatchException ex) {
                                        System.out.println("\n\t!--- You must input a number ---!\n");
                                        input.next();//Clear the user input
                                        repeat = true;//to true to repeat the loop
                                    } catch (NegativeValueException ex) {
                                        System.out.println("\n\t!--- You must input a positive number ---!\n");
                                        repeat = true;//true to repeat the loop
                                    }
                                } while (repeat);

                                chosenGoal.setDesiredGoal(newGoalAmount);
                                //Set if the enw goal is achieved
                                chosenGoal.setIsAchieved((chosenGoal.getDesiredGoal() <= chosenGoal.getCurrentBudget()));

                                System.out.println("\nWould you like to update another attribute?");
                                System.out.println("------------------------------------------------------------");
                                System.out.println("(Y) Yes\n(N) No");
                                System.out.print("Select: ");
                                char anotherUpdate = input.next().toUpperCase().charAt(0);
                                switch (anotherUpdate) {
                                    //ifthe user wants to update another attribute
                                    case 'Y' -> {
                                        repeat = true;
                                    }
                                    //if they dont want to
                                    case 'N' -> {
                                        repeat = false;
                                    }
                                    //if they did not choose amy of the options
                                    default -> {
                                        System.out.println("\n\tWe hope you reach your goal!\n");
                                    }

                                }

                            }

                        }

                    }
                } while (repeat);
            }
            case 'I' -> {
                if (goals.isEmpty()) {
                    System.out.println("\n\t!--- You do not have any savings goals ---!\n\n");
                    break;
                }

                System.out.println("\nChoose a goal and see the information about it");
                System.out.println("----------------------------------------------------------");
                for (int i = 0; i < goals.size(); i++) {
                    System.out.println("(" + (char) ('A' + i) + ") Goal Name: " + goals.get(i).getGoalName());
                }

                System.out.print("Select: ");
                char selectGoal = input.next().toUpperCase().charAt(0);
                boolean isGoalFound = ((selectGoal - 'A') < goals.size()) && (selectGoal >= 'A' && selectGoal <= 'Z');
                if (isGoalFound) {
                    FinancialGoal chosenGoal = goals.get(selectGoal - 'A');
                    System.out.printf("""
                                       \nSelected goal information
                                       ----------------------------------------------------------
                                       Goal Name: %s
                                       Goal Amount: %.2f
                                       Current Amount: %.2f
                                       Achievement: %s """, chosenGoal.getGoalName(), chosenGoal.getDesiredGoal(), chosenGoal.getCurrentBudget(), (chosenGoal.isIsAchieved()) ? "Achieved\n" : "Did not achieve\n");
                }
            }
            case 'E' -> {
                System.out.println("\n\n");
                break;
            }
        }
        System.out.println("---------------------------------------------------------\n\n");

    }

    public static void currentlyExpense(Account userChosenAccount, String title) {

        //Printing out the title for the user
        System.out.println("\n\n---------------------------------------------------------");
        System.out.println(title);
        System.out.println("---------------------------------------------------------");
        //Returning the amount of expense on the current day
        double totalAmountOfTransactionCurrently = totalAmountCurrently("Expense", userChosenAccount);
        //Printing out the total amount of expense on the current day
        System.out.println("You have currently spent a total of " + totalAmountOfTransactionCurrently + "AED");
        //Printing out the categories where the user spent their money on
        System.out.println("For the following categories:");
        int below = 0;
        int over = 0;
        int within = 0;
        //Iterate through each transaction of the user chosen account
        for (int i = 0; i < userChosenAccount.getTransactions().size(); i++) {
            //To check whether the type of transaction is expense
            boolean isExpenseOrBuy = userChosenAccount.getTransactions().get(i).getTypeOfTransaction().equals("Expense") || userChosenAccount.getTransactions().get(i).getTypeOfTransaction().equals("Buy");
            //If the transaction type is Expense
            if (isExpenseOrBuy) {
                //Assigning the transaction to a variable
                Category categoryTransaction = userChosenAccount.getTransactions().get(i).getCategory();
                //Getting the category of that transaction
                //Getting the category name of that transaction
                String categoryName = categoryTransaction.getCategoryName();
                //Getting the minimum budget of the category
                double categoryMinBudget = categoryTransaction.getMinBudget();
                //Getting the maximum budget of the category
                double categoryMaxBudget = categoryTransaction.getMaxBudget();
                //Getting the amount of expense on that category
                double expenseAmount = userChosenAccount.getTransactions().get(i).getAmount();
                //Declaring a String variable
                String status;

                //If the expense amount is less than the inimum budget on the category
                if (expenseAmount < categoryMinBudget) {
                    //The status will be "Below Budget"
                    status = "Below Budget";
                    below++;

                    //Else if the expense amount on that category is more than the maximum budget     
                } else if (expenseAmount > categoryMaxBudget) {
                    //The status will be "Over Budget"
                    status = "Over Budget";
                    over++;
                    //Else if the expense amount is between the minimum and maximum budget    
                } else {
                    //The status will be "Within Limit"
                    status = "Within Limit";
                    within++;
                }

                //Printing out the information about the expense of today's with stating if the amount of expense exceeded the minimum or maximum limit
                System.out.printf("""
                                                   \nCategory: %s
                                                   ---------------------------------------------------------
                                                   Minimum Budget: %.3f AED
                                                   Maximum Budget: %.3f AED
                                                   Expense Amount: %.3f AED
                                                   Status: %s 
                                                  """, categoryName, categoryMinBudget, categoryMaxBudget, expenseAmount, status);
            }
        }

        System.out.println("---------------------------------------------------------");
        //These statements will either print if 
        System.out.print((below != 0) ? "Number of categories spent below the limit: " + below + "\n" : "");
        System.out.print((over != 0) ? "Number of categories spent over the limit: " + over + "\n" : "");
        System.out.print((within != 0) ? "Number of catgories spent within the limit: " + within + "\n" : "");
        double totalIncome = 0;
        for (int i = 0; i < userChosenAccount.getTransactions().size(); i++) {
            if (userChosenAccount.getTransactions().get(i).getTypeOfTransaction().equals("Income")) {
                totalIncome += userChosenAccount.getTransactions().get(i).getAmount();
            }
        }
        //The percentage spent today
        if (totalIncome != 0) {
            double percentageSpentToday = (totalAmountOfTransactionCurrently / totalIncome) * 100;
            System.out.println("---------------------------------------------------------");
            System.out.printf("Percentage of Total Balance Spent Today: %.1f%s %s\n", percentageSpentToday, "%", (percentageSpentToday == 100) ? "(approximetaly)" : "");
        }
        System.out.println("---------------------------------------------------------");
        System.out.println("\n\n");

    }

    public static void weeklyExpense(Account userChosenAccount, String title) {
        System.out.println("\n\n---------------------------------------------------------");
        System.out.println(title);
        System.out.println("---------------------------------------------------------");

        //Initialize the most recent transaction date
        Date latestTransactionDate = null;
        //for loop to find the latest transaction date
        for (int i = 0; i < userChosenAccount.getTransactions().size(); i++) {
            Transaction transaction = userChosenAccount.getTransactions().get(i);
            //Checking if the latest transaction date is null OR if there is a transaction that is after the current assigned transaction in the variable "latestTransaction"
            //This condition helps to find the latest (most recent) transaction
            if (latestTransactionDate == null || transaction.getDateOfTransaction().after(latestTransactionDate)) {
                latestTransactionDate = transaction.getDateOfTransaction();
            }
        }

        // If there are no transactions for this account, we will break from this method
        if (latestTransactionDate == null) {
            System.out.println("\n!--- No transactions available ---!\n");
            return;
        }

        //But if there happened to be a transaction, the following will be applied:
        //Initializing a Calendar object
        Calendar calendar = Calendar.getInstance();
        //Setting the calendar from the date of latest transaction
        calendar.setTime(latestTransactionDate);
        //If the day of the week for the latestTransaction was Sunday
        if (calendar.get(Calendar.DAY_OF_WEEK) == Calendar.SUNDAY) {
            //Then assign it to Monday
            calendar.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
            //Then move to the previous Monday if today is not Monday, thi is to ensure that we are starting form the first day of the week
            calendar.add(Calendar.WEEK_OF_YEAR, -1);
            //If not
        } else {
            calendar.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);

        }

        //Creating a list that will hold the total expenses for each week
        //We used an arraylist since we do not know the exact number of weeks that would be saved in an array
        //Therefore an arraylist is being used since it can expand dynamically
        List<Double> weeklyExpenses = new ArrayList<>();

        double totalIncome = 0;
        //Calculating the total income of the user
        for (int i = 0; i < userChosenAccount.getTransactions().size(); i++) {
            if (userChosenAccount.getTransactions().get(i).getTypeOfTransaction().equals("Income")) {
                totalIncome += userChosenAccount.getTransactions().get(i).getAmount();
            }
        }

        // Loop to go back through each week
        while (true) {
            // Start of week is Monday
            Date startOfWeek = calendar.getTime();

            // Moving the calendar to Sunday (end of the week)
            calendar.add(Calendar.DAY_OF_MONTH, 6);
            // Then assign it to endOfWeek
            Date endOfWeek = calendar.getTime();

            // Initializing totalExpenseWeekly
            double totalExpenseWeekly = 0;
            // For loop that iterates through each transaction for the chosen account that the user selected
            for (int i = 0; i < userChosenAccount.getTransactions().size(); i++) {
                // Assigning a transaction
                Transaction transaction = userChosenAccount.getTransactions().get(i);
                // Getting the transaction date for a specific transaction
                Date transactionDate = transaction.getDateOfTransaction();
                // A boolean variable to check if the transaction is an expense
                boolean isExpenseType = transaction.getTypeOfTransaction().equals("Expense") || transaction.getTypeOfTransaction().equals("Buy");
                // If the transaction date is not before the first day of the week and not after the last day of the week, and the transaction is an expense
                if (!transactionDate.before(startOfWeek) && !transactionDate.after(endOfWeek) && isExpenseType) {
                    // Then the amount of expense on that week will be added
                    totalExpenseWeekly += transaction.getAmount();
                }
            }

            // The total expense of each week will be added to the arraylist
            weeklyExpenses.add(totalExpenseWeekly);
            // Display to the user the start and end week date with the total amount of expense
            System.out.println("Spendings from (" + startOfWeek + ") to (" + endOfWeek + "): " + totalExpenseWeekly + " AED");

            if (totalIncome != 0) {
                double percentageSpentThisWeek = (totalExpenseWeekly / totalIncome) * 100;
                System.out.printf("Percentage of Total Balance Spent for This Week: %.1f%s %s\n", percentageSpentThisWeek, "%", (percentageSpentThisWeek == 100) ? "(approximately)" : "");
            }

            // After we calculated the spendings for the current week, the following method will move to the previous week
            calendar.add(Calendar.WEEK_OF_YEAR, -1);

            // Getting the very first transaction from the user
            Date firstTransactionDate = userChosenAccount.getTransactions().get(userChosenAccount.getTransactions().size() - 1).getDateOfTransaction();
            // To check if the first transaction is NOT after the startOfWeek (Monday)
            if (!startOfWeek.after(firstTransactionDate)) {
                // If the current week's start is not after the first transaction, stop the loop
                break;
            }

        }

        System.out.println("---------------------------------------------------------");
        System.out.println("\n\n");
    }

    public static void monthlyExpense(Account userChosenAccount, String title) {
        //An array to hold the expenses of each month
        //We did not use an array list since we know that there are 12 months in a year...
        double[] monthlyExpenses = new double[12];
        //For loop that iterates each transaction
        for (int i = 0; i < userChosenAccount.getTransactions().size(); i++) {
            //Assigning a transaction in a Transaction object
            Transaction transaction = userChosenAccount.getTransactions().get(i);
            //Creating a an instance of Calendar object 
            Calendar transactionDate = Calendar.getInstance();
            //Setting the Calendar object transactionDate to be the date of a transaction from each iteration
            transactionDate.setTime(transaction.getDateOfTransaction());
            //Getting the month of that transaction, it would be from 0 to 11
            //Where 0 is January and 11 is December
            int month = transactionDate.get(Calendar.MONTH);
            //Getting the year of that transaction
            int year = transactionDate.get(Calendar.YEAR);

            //Creating an object of Calendar for the current date
            Calendar currentDate = Calendar.getInstance();
            //Getting the year of the current date, since this is 2024, the year will be 2024
            int currentYear = currentDate.get(Calendar.YEAR);
            //If the year of the transaction is the same as this current year AND the transaction is of expense type
            if (year == currentYear && (transaction.getTypeOfTransaction().equals("Expense") || transaction.getTypeOfTransaction().equals("Buy"))) {
                //Add the amount of transaction in the month of that transaction
                /*
                                month is the value of the month where the transaction happened
                                Which could be from 0 to 11, where 0 is January and 11 is December
                                For example, if we had two transactions that happened at the month value of 4 (which is May)
                                The amount of those transactions will be added to the array that is at index 4
                 */
                monthlyExpenses[month] += transaction.getAmount(); // Add to the corresponding month
            }
        }

        // Display monthly expenses
        System.out.println("\n\n---------------------------------------------------------");
        System.out.println(title);
        System.out.println("---------------------------------------------------------");

        if (userChosenAccount.getTransactions().isEmpty()) {
            System.out.println("\n!--- No transactions available ---!\n");
            return;
        }

        double totalIncome = 0;
        for (int i = 0; i < userChosenAccount.getTransactions().size(); i++) {
            if (userChosenAccount.getTransactions().get(i).getTypeOfTransaction().equals("Income")) {
                totalIncome += userChosenAccount.getTransactions().get(i).getAmount();
            }
        }

        for (int i = 0; i < monthlyExpenses.length; i++) {
            System.out.println("Month " + (i + 1) + ": \nExpense " + monthlyExpenses[i] + " AED");
            if (totalIncome != 0) {
                double percentageSpentThisMoth = (monthlyExpenses[i] / totalIncome) * 100;
                percentageSpentThisMoth = Math.min(percentageSpentThisMoth, 100);
                System.out.printf("Percentage of Total Balance Spent at Month  %d is %.1f%s %s\n", (i + 1), percentageSpentThisMoth, "%", (percentageSpentThisMoth == 100) ? "(approximetaly)" : "");

            }
        }

        System.out.println("---------------------------------------------------------");
        System.out.println("\n\n");

    }

    public static void yearlyExpense(Account userChosenAccount, String title) {
        System.out.println("\n\n---------------------------------------------------------");
        System.out.println(title);
        System.out.println("---------------------------------------------------------");

        Date latestTransactionDate = null;
        for (int i = 0; i < userChosenAccount.getTransactions().size(); i++) {
            Transaction transaction = userChosenAccount.getTransactions().get(i);
            if (latestTransactionDate == null || transaction.getDateOfTransaction().before(latestTransactionDate)) {
                latestTransactionDate = transaction.getDateOfTransaction();
            }
        }

        if (latestTransactionDate == null) {
            System.out.println("\n!--- No transactions available ---!\n");
            return;
        }
        //getting an instance of Calendar
        Calendar calendar = Calendar.getInstance();
        //getting the year of the current calendar
        int currentYear = calendar.get(Calendar.YEAR);
        //creating another instance
        Calendar latestTransaction = Calendar.getInstance();
        //and asssingning  it to be the date of the latest tranaciton
        latestTransaction.setTime(latestTransactionDate);
        //getting the year of the latest transaction
        int latestTransactionYear = latestTransaction.get(Calendar.YEAR);
        //arraylist of spendings
        ArrayList<Double> eachYearSpendings = new ArrayList<>();
        double totalExpenseYearly = 0;
        //checks everytime if the latest trasnaction is less than the current year
        while (currentYear >= latestTransactionYear) {
            for (int iterations = 0; iterations < userChosenAccount.getTransactions().size(); iterations++) {
                //Assigning a transaction
                Transaction transaction = userChosenAccount.getTransactions().get(iterations);
                //Getting the transaction date for a specific transaction
                Calendar transactionDate = Calendar.getInstance();
                //Setting the Calendar object transactionDate to be the date of a transaction from each iteration
                transactionDate.setTime(transaction.getDateOfTransaction());
                //Getting the year of that transaction
                int transactionYear = transactionDate.get(Calendar.YEAR);

                if (transactionYear == currentYear && (transaction.getTypeOfTransaction().equals("Expense") || transaction.getTypeOfTransaction().equals("Buy"))) {
                    totalExpenseYearly += transaction.getAmount();
                }
            }

            eachYearSpendings.add(totalExpenseYearly);

            System.out.println("Spendings of the year " + currentYear + ": " + totalExpenseYearly + " AED");
            double totalIncome = 0;

            for (int i = 0; i < userChosenAccount.getTransactions().size(); i++) {
                if (userChosenAccount.getTransactions().get(i).getTypeOfTransaction().equals("Income")) {
                    totalIncome += userChosenAccount.getTransactions().get(i).getAmount();
                }
            }
            if (totalIncome != 0) {
                //calculate percentage of spendings this year
                double percentageSpentThisYear = (totalExpenseYearly / totalIncome) * 100;
                System.out.printf("Percentage of Expense of Total Balance of the year %d: %.1f%s %s\n", currentYear, percentageSpentThisYear, "%", (percentageSpentThisYear == 100) ? "(approximetaly)" : "");
            }
            currentYear--;

        }

        System.out.println("---------------------------------------------------------");
        System.out.println("\n\n");
    }
}
