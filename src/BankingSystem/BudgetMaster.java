package BankingSystem; 

import java.util.Scanner;
import java.util.InputMismatchException;

public class BudgetMaster {

    static User user = new User(10);
    static Category category = new Category(user);
    static Transaction Transaction = new Transaction();
    static UpdateTransaction updateTransaction = new UpdateTransaction();
    static GenerateFinancialReport generateReport = new GenerateFinancialReport(user);
    public static void main(String[] args) {
        int userChoice;
        do {
            DislayMenu();
            userChoice = UserMenuChoice();
            switch (userChoice) {
                case 1:
                    createNewAccount();
                    break;
                case 2:
                    LogNewTransaction();
                    break;
                case 3:
                    UpdateTransaction();
                    break;
                case 4:
                    SetUpdateBudgetLimits();
                    break;
                case 5:
                    TrackProgress();
                    break;
                case 6:
                    GenerateFinancialReports();
                    break;
                case 7:
                    NewExtraFunctionality();
                    break;

                default:
                    System.out.println("Thank You for Using CSC301's BudgetMaster™ (Your Personal Finance Manager), See You Again.");
            }
        } while (userChoice != 0);
    }

    public static void DislayMenu() {

        System.out.println("------------------------------------------------------------");
        System.out.println("Personal Finance Manager System (BudgetMaster™), Fall 24-25");
        System.out.println("------------------------------------------------------------");
        System.out.println("1. Create a new account and check accounts information");
        System.out.println("2. Log a new transaction (Income, Expense, Transfer, etc.)");
        System.out.println("3. Update transaction details (amount, category, date, notes, etc.)");
        System.out.println("4. Set or update budget limits for various categories.");
        System.out.println("5. Track progress towards budget goals and financial objectives.");
        System.out.println("6. Generate financial reports (monthly, quarterly, annual, etc.)");
        System.out.println("7. ChatBot For Creating an Emergency Account.");
        System.out.println("0. Exit");
        System.out.println("------------------------------------------------------------");
    }

    public static int UserMenuChoice() {
        Scanner input = new Scanner(System.in);
        int choice = 0;

        do {
            try {

                System.out.print("Your Choice (0, 1, 2, 3, 4, 5, 6, 7): ");
                choice = input.nextInt();

                if (choice > 7) {
                    System.out.println("\n\t!--- You should choose a number from the menu ---!\n");
                }

            } catch (InputMismatchException ex) {
                System.out.println("\n\t!--- You must input a number ---!\n");
                input.next();
                choice = 8;
            }
        } while (choice > 7);

        return choice;
    }

    public static void createNewAccount() {
        user.createAccount();
    }

    public static void LogNewTransaction() {
        Transaction.newTransaction(user);

    }

    public static void UpdateTransaction() {
        updateTransaction.updateTransaction(user);
    }

    public static void SetUpdateBudgetLimits() {
        category.settingBudgetLimit(user);

    }

    public static void TrackProgress() {
        FinancialGoal.trackProgress(user);
    }

    public static void GenerateFinancialReports() {
        generateReport.generateReport(user);
    }

    public static void NewExtraFunctionality() {
        new EmergencyChatBot(user);
    }
}
