package BankingSystem;

import java.lang.Exception;
import java.util.Calendar;
import java.util.InputMismatchException;
import java.util.Scanner;

public class UpdateTransaction{

    public void updatingTheDate(Transaction selectedTransaction) {
        Scanner input = new Scanner(System.in);
        Calendar calendar = Calendar.getInstance();
        int currentYear = calendar.get(Calendar.YEAR);

        try {
            int year = 0, month = 0, day = 0;

            //Prompting the user for specific year
            System.out.print("Enter the year: ");
            //Taking user input
            year = input.nextInt();
            //If the year is less than 2000 and more than the value of the current year
            if (year < 2000 || year > currentYear) {
                throw new IllegalArgumentException("\n\t!--- Year must be between 2000 and the current year ---!\n");
            }

            do {
                //Prompting the user to input the month
                System.out.print("Enter the month (1-12): ");
                //Taking the user input
                month = input.nextInt();
                //If the value is less than 1 or more than 12
                if (month < 1 || month > 12) {
                    //Throw an illegal argument exception
                    System.out.println("\n\t!--- Month must be between 1 and 12 ---!\n");
                }
            } while (month < 1 || month > 12);

            do {
                //Prompt the user to enter the day of the month
                System.out.print("Enter the day of the month: ");
                //Taking user input
                day = input.nextInt();
                //Check if the day is less than 1 or more than 31... which is an invalid value for a day
                if (day < 1 || day > 31) {
                    //Print message
                    System.out.println("\n\t!--- Day must be between 1 and 31 ---!\n");
                }
            } while (day < 1 || day > 31);

            //Turning off lenient mode to make sure that invalid dates like Feb 30 or April 31 cause an error
            calendar.setLenient(false);
            //Set the year
            calendar.set(Calendar.YEAR, year);
            //Set the month 
            calendar.set(Calendar.MONTH, month - 1); //Where 0 is January and 11 is December...
            //And finally set the date
            calendar.set(Calendar.DAY_OF_MONTH, day);

            //This step is important because it will throw an exception if
            //For example the user input a wrong date... like February 30 which does not exist
            calendar.getTime();

            //However... if no exception occured, then we assign a variable of type Date 
            //That will have the new date updated from the user input
            java.util.Date newDate = calendar.getTime();
            //Then se the new date for the selected transaction
            selectedTransaction.setDateOfTransaction(newDate);
            //Print the message for the user that the date has been updated
            System.out.println("\n\t<----- Transaction updated successfully ----->\n");
            System.out.println("Updated Transaction: " + selectedTransaction + "\n");
            //Exception handling...
        } catch (InputMismatchException e) {
            System.out.println("Invalid input, please enter numeric values.");
        } catch (IllegalArgumentException e) {
            System.out.println("\n\t!--- Invalid date! Please enter a valid year, month, and day! ---!\n");
        }
    }

    public void updateTransaction(User user) {
        System.out.println("\n------------------------------------------------------------");
        System.out.println("You are in the updating Transaction section");
        System.out.println("------------------------------------------------------------");

        Scanner input = new Scanner(System.in);
        // List all accounts
        try {
            System.out.println("Available accounts:");
            if (!user.getUserAccounts().isEmpty()) {// call the getUserAccounts ArrayList from the Userclass and check for available accounts
                for (int i = 0; i < user.getUserAccounts().size(); i++) {//iterate through all accounts/elements in the ArrayList
                    String accountName = user.getUserAccounts().get(i).getAccountName();//
                    String accountType = user.getUserAccounts().get(i).getAccountType();
                    System.out.println((char) ('A' + i) + ". " + accountName + "(" + accountType + ")");//prints the account details
                }
            }
            System.out.print("Select the account (A, B, C, etc.): ");
            char accountChar = input.next().toUpperCase().charAt(0);
            // Validate account selection
            boolean accountCondition = (accountChar >= 'A' && accountChar <= 'Z') && ((accountChar - 'A') < user.getUserAccounts().size());

            if (accountCondition) {
                Account selectedAccount = user.getUserAccounts().get(accountChar - 'A');

                if (selectedAccount.getTransactions().isEmpty()) {
                    System.out.println("\n\t!--- No transactions found for this account ---!\n");
                    return;
                }
                boolean updateMoreTransactions = true; // To control updating multiple transactions
                do {
                    // List transactions for the selected account
                    System.out.println("\nTransactions for this account:");
                    System.out.println("------------------------------------------------------------");

                    for (int i = 0; i < selectedAccount.getTransactions().size(); i++) {
                        System.out.println((i + 1) + ". " + selectedAccount.getTransactions().get(i));
                    }

                    System.out.print("Enter the transaction number you want to update: ");
                    int transactionIndex = input.nextInt() - 1;

                    if (transactionIndex < 0 || transactionIndex >= selectedAccount.getTransactions().size()) {
                        System.out.println("\n\t!--- Invalid transaction selected. Try again. ---!\n");
                        return;
                    }

                    Transaction selectedTransaction = selectedAccount.getTransactions().get(transactionIndex);
                    System.out.println("Selected Transaction: " + selectedTransaction);

                    boolean updateMoreCategories = true; // To control updating different categories of the same transaction
                    do {
                        // Ask the user what they want to update
                        System.out.println("\nWhat would you like to update?");
                        System.out.println("------------------------------------------------------------");

                        System.out.println("1. Date\n2. Note");
                        System.out.print("Select an option: ");
                        int option = input.nextInt();

                        // Update based on user selection
                        switch (option) {
                            case 1 -> {
                                updatingTheDate(selectedTransaction);
                            }

                            case 2 -> {
                                // Update Note
                                System.out.print("Enter new note: ");
                                input.nextLine();  // Clear buffer
                                String newNote = input.nextLine();
                                selectedTransaction.setNote(newNote);
                                System.out.println("\n\t<----- Transaction updated successfully ----->\n");
                                System.out.println("Updated Transaction: " + selectedTransaction + "\n");
                            }

                            default -> {
                                System.out.println("\n\t!--- Invalid option selected ---!\n");
                            }

                        }

                    

                        // Ask if the user wants to update another category of the same transaction
                        System.out.println("\nWould you like to update another attribute of this transaction?");
                        System.out.println("------------------------------------------------------------");

                        System.out.print("1. Yes\n2. No, return to transaction list\nSelect: ");
                        int categoryChoice = input.nextInt();

                        if (categoryChoice != 1) {
                            updateMoreCategories = false;  // Exit the category update loop
                        }

                    } while (updateMoreCategories);

                    // Ask if the user wants to update another transaction or exit
                    System.out.println("\nWould you like to update another transaction?");
                    System.out.println("------------------------------------------------------------");
                    System.out.print("1. Yes\n2. No, exit to the main menu\nSelect: ");
                    int transactionChoice = input.nextInt();

                    if (transactionChoice != 1) {
                        updateMoreTransactions = false;  // Exit the transaction update loop
                    }

                } while (updateMoreTransactions);

            } else {
                System.out.print("\n\t!--- Wrong input, try again later ---!\n");
            }
        } catch (InputMismatchException e) {
            System.out.println("\n\t!--- Invalid input. Please enter the correct information. ---!\n");
            input.next();

        } catch (Exception e) {
            System.out.println("An error occured " + e.getMessage() + " ---!\n\n");
        }

    }

}
