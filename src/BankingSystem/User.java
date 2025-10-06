package BankingSystem;

import java.util.*;

public class User {

    final int id;
    User user;
    private ArrayList<Category> categories;
    private ArrayList<Account> accounts; //Store all user accounts

//Constructor
    User(int id) {
        this.id = id;
        this.categories = new ArrayList<>();
        this.accounts = new ArrayList<>();
        // Adding a default Current Account
        accounts.add(new CurrentAccount(1000, 0.0, "My Current", "Current Account", new ArrayList<>()));
    
    }

    //Get all user categories 
    public ArrayList<Category> getCategories() {
        return categories;
    }

    //Get all user accounts
    public ArrayList<Account> getUserAccounts() {
        return accounts;
    }

    public void addToCategories(Category category) {
        categories.add(category);
    }

    //User can add new account
    public void addAccount(Account account) {
        accounts.add(account);
    }

    //Create account
    public void createAccount() {
        Scanner input = new Scanner(System.in);
        System.out.println("\n------------------------------------------------------------");
        System.out.println("Create new account and check accounts information");
        System.out.println("------------------------------------------------------------");
        for (int i = 0; i < getUserAccounts().size(); i++) {
            System.out.println("(" + (char) ('A' + i) + ") " + getUserAccounts().get(i).getAccountName() + " [" + getUserAccounts().get(i).getAccountType() + "]");
        }

        System.out.println("(1) Create a new account");
        System.out.println("(0) Exit from creating account");
        System.out.print("Select: ");
        char userInput = input.next().toUpperCase().charAt(0);

        if (((userInput - 'A') < getUserAccounts().size()) && (userInput >= 'A' && userInput <= 'Z')) {
            Account userAccount = getUserAccounts().get(userInput - 'A');
            System.out.println("\nDisplay " + userAccount.getAccountName() + " account information");
            System.out.println("------------------------------------------------------------");
            System.out.printf("""
                              Account ID: %d
                              Account Balance: %.3f AED
                              Account Type: %s
                              Account Transactions:\n %s \n\n
                               """, userAccount.getId(), userAccount.getBalance(), userAccount.getAccountType(), userAccount.getTransactions());

        } else {
            switch (userInput) {
                case '1':
                    System.out.println();
                    System.out.println("\n------------------------------------------------------------");
                    System.out.println("You chose to create a new account");
                    System.out.println("------------------------------------------------------------");
                    System.out.println("""
	                Choose Account Type:
	                (C) Current
	                (S) Savings
	                (I) Investments 
	                """);
                    System.out.print("Select: ");
                    char accountType = input.next().toLowerCase().charAt(0);

                    Account newAccount = null;

                    int userAccountID = 0;
                    boolean repeat;

                    do {
                        repeat = false;
                        for (int i = 0; i < getUserAccounts().size(); i++) {
                            userAccountID = (int) (Math.random() * 9000) + 1000;
                            if (getUserAccounts().get(i).getId() == userAccountID) {
                                repeat = true;
                            }
                        }

                    } while (repeat);

                    switch (accountType) {
                        case 'c':
                            System.out.print("Enter Account Name: ");
                            input.nextLine();
                            String accountName = input.nextLine();
                            
                            newAccount = (Account) new CurrentAccount(userAccountID, 0.0, accountName, "Current Account", null);
                            break;
                        case 's':
                            System.out.print("Enter Account Name: ");
                            input.nextLine();
                            accountName = input.nextLine();
                            double balance = 0;
                            newAccount = new SavingsAccount(userAccountID, balance, accountName, "Savings Account", null);
                            break;
                        case 'i':

                            System.out.print("Enter Account Name: ");
                            input.nextLine();
                            accountName = input.nextLine();
                            balance = 0;
                            newAccount = new InvestmentsAccount(userAccountID, balance, accountName, "Investments Account", null);
                            break;

                        default:
                            System.out.println("\n\t!--- Invalid account type ---!\n");
                            return;
                    }

                    addAccount(newAccount);
                    if (accountType == 'c') {
                        System.out.println("\n\t<-----New Current account created successfully----->");
                        System.out.println();
                    }
                    if (accountType == 's') {
                        System.out.println("\n\t<-----New Savings account created successfully----->");
                        System.out.println();
                    }
                    if (accountType == 'i') {
                        System.out.println("\n\t<-----New Investments account created successfully----->");
                        System.out.println();
                    }
                    break;
                case '0':
                    System.out.println("<-----You chose to exit from creating a new account ----->");
                    break;
                default:
                    System.out.println("\n\t!--- Invalid choice ---!\n");

            }
        }
    }
}
