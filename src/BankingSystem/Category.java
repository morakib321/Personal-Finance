

package BankingSystem;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Category{

    static Category newOne;
    //Defining the variables for Category class
    private String categoryName;
    private double minBudget;
    private double maxBudget;
    private boolean repeat;
    private User user;

    //Constructor
    public Category(User user) {
        this.user = user;
    }

    public Category(String categoryName, double minBudget, double maxBudget) {
        this.categoryName = categoryName;
        this.minBudget = minBudget;
        this.maxBudget = maxBudget;
    }

    //A method to check if the input of the user is valid or not
    public double checkingInputValidation(String message, boolean isMin) {
        //The variable (repeat) is a boolean types variable that will be used in the while loop
        //It will be false when still the input is not valid from the user
        //And it will be true if the input was valid, and the loop will not get repeated ince it is true
        repeat = false;
        //Scanner object
        Scanner input = new Scanner(System.in);
        //Initializing the (amount) to be at 0
        double amount = 0;
        //The while loop will only run if the (repeat) is false
        while (!repeat) {
            /*Printing out the desired message to the user
              The message can either be about entering the minimum budgt or the maximum budget
             */
            System.out.print(message);
            /*Try-and-catch, since there could be possible exceptions happening such as the pre-defined InputMismatchException
            * and a custom or user-defined exception NegativeBudgetException
             */
            try {
                //Taking the user input as a double, here an InputMismatchException might be thrown if the user inputs anything else than a number
                amount = input.nextDouble();
                //If the input amount was less than 0 or a negative value
                if (amount < 0) {
                    //A custom exception will be thrown and catched later with a message
                    throw new NegativeValueException ("");
                    //Else, if the amount is not a negative,
                    //the next thing that will be checked on is if the method was called for taking the minimum budget or the maximum budget
                    //Here, if (isMin) was true, then we are asking the user to input the minimum budget, hence we will get into the if statement
                } else if (isMin) {
                    /*When we are dealing with the minimum budget, we need to check 
                    if the (amount) the user input is more than or equal to the maximum budget, while the maximum budget not being zero (0)
                     */
                    //If this condition is true...

                    if (amount >= getMaxBudget() && getMaxBudget() != 0) {
                        //A message to the user will be given on the screen, clarifying what they should do when they enter the (amount) again
                        System.out.print("\n\t!--Error: The minimum budget must be less than the maximum budget--!\n\nEnter again:\n");
                        //Then, the while loop will be repeated since the boolean (repeat) is still false
                        //Else, if the (amount) of minimum budget is less than the maximum budget, while the maximum budget is not zero (0)  
                    } else {
                        //Then the loop will be stopped and not repeating, and the value of (amount) is considered as valid
                        repeat = true;
                    }
                    //Here, if (isMin) was false, meaning that the value we are taking form the user is the maximum budget  
                } else if (!isMin) {

                    //We will check if the amount entered is less than or equal to the minimum budget, which is what we do not want to happen
                    if (amount <= getMinBudget()) {
                        //A message will appear to the user to clarify what they should do to enter again the desired true value
                        System.out.print("\n\t!--Error: The maximum budget must be more than the minimum budget--!\n\nEnter again:\n");
                        //Else, is the (amount) is more than the minimum budget, which is logically true  
                    } else {
                        //Then the boolean (repeat) will be set to true, and the while loop will not be repeated, and the (amount) will be taken
                        repeat = true;
                    }
                }
                //To catch the possible exception that could be thrown when the user types a character while inputting the (amount), which should be a number
            } catch (InputMismatchException ex) {
                //A message will appear to the user the type of exception that happened when they enter an input mismatch value
                System.out.println("\n\t!--Exception: You should input a number--!\n");
                input.next();    //The input the user entered will be cleared
                //To catch an exception when the value entered is less than zero or negative
            } catch (NegativeValueException ex) {
                //A message will appear to the user to tell them what they should have done
                System.out.println("\n\t!--Exception: The value must be positive--!\n");
            }

        }
        //Return the (amount) when the value (repeat) is true, meaning that there were no exceptions or invalid inputs happened
        return amount;
    }

    public double checkingNewMinBudgetValidation(String message) {
        Scanner input = new Scanner(System.in);
        double amount = 0;
        repeat = false;
        while (!repeat) {
            try {

                System.out.print(message);
                amount = input.nextDouble();

                if (amount < 0) {
                    throw new NegativeValueException ("");
                }
                repeat = true;

            } catch (NegativeValueException ex) {
                System.out.println("\n\t!--Exception: The budget must be positive--!\n");

            } catch (InputMismatchException ex) {
                System.out.println("\n\t!--Exception: The input must be a number--!\n");
                input.next();
            }

        }

        return amount;

    }

    public double checkingNewMaxBudgetValidation(String message, double minBudget) {
        Scanner input = new Scanner(System.in);
        double amount = 0;
        repeat = false;
        while (!repeat) {
            try {
                System.out.print(message);
                amount = input.nextDouble();

                if (amount < 0) {
                    throw new NegativeValueException("");

                } else if (amount <= minBudget) {
                    throw new IllegalArgumentException("");
                }
                repeat = true;

            } catch (NegativeValueException ex) {
                System.out.println("\n\t!--Exception: The budget must be positive--!\n");

            } catch (IllegalArgumentException ex) {
                System.out.println("\n\t!--Exception: The maximum budget must be more than the minimum budget--!\n");

            } catch (InputMismatchException ex) {
                System.out.println("\n\t!--Exception: The input must be a number--!\n");
                input.next();

            }
        }
        return amount;

    }

    //Method for setting or updating the budget limit
    public void settingBudgetLimit(User user) {

        boolean start = false;

        do {
            //Creating a Scanner object
            Scanner input = new Scanner(System.in);
            //Title
            System.out.println("\n------------------------------------------------------------");
            System.out.println("You chose to set or update budget limits for various categories");
            System.out.println("------------------------------------------------------------");

            //Printing out the list of categories
            int index = 0;
            for (Category category : user.getCategories()) {
                System.out.println("(" + (char) ('A' + index) + ") " + category.getCategoryName());
                index++;
            }
            //Prints out the option if the user wants to create a new category
            System.out.println("(1) Create a new category");
            System.out.print("(0) Exit from setting/updating a category\nSelect: ");

            //Taking the user input and generate it as upper case and defining it as a char or a character
            char userInput = input.next().toUpperCase().charAt(0);

            //If the user inputs the character '1'
            if (userInput == '1') {
                System.out.println("\n------------------------------------------------------------");
                System.out.println("You chose to create a new category");
                System.out.println("------------------------------------------------------------");
                System.out.print("Name your category: ");
                input.nextLine();
                String newCategoryName = input.nextLine();
                boolean notFound = true;

                for (int i = 0; i < user.getCategories().size(); i++) {
                    //Prompt the user to name the category they want to assign a budget limit for
                    if (user.getCategories().get(i).getCategoryName().equalsIgnoreCase(newCategoryName)) {
                        System.out.println("\n\t!--Error: This category already exists--!\n");
                        notFound = false;
                    }
                }
                if (notFound) {
                    //Calling a method that prompts the user for the minimum budget and checks if there could be any possible exceptions
                    minBudget = checkingNewMinBudgetValidation("Set your Minimum Budget on " + newCategoryName + ": ");
                    //Calling a method that prompts the user for the maximum budget and checks if there could be any possible exceptions
                    maxBudget = checkingNewMaxBudgetValidation("Set your Maximum Budget on " + newCategoryName + ": ", minBudget);
                    //If everything is clear, the new category will be added to the list of categories in the user object
                    newOne = new Category(newCategoryName, minBudget, maxBudget);

                    user.addToCategories(newOne);
                    System.out.println(user.getCategories());
                    //A message for the user to show that the update or setting a new category was successful
                    System.out.println("\n\t*---- Set/Updated successfully! ----*\n");
                    start = false;
                }

                //If the user chose character '0' which is to exit from the method of setting or updating a category  
            } else if (userInput == '0') {
                //Printing new lines just for organization
                System.out.println("\n\n");
                //Breaking from the method and the loop
                break;

            } //Else if the user inputs a value that is less than the size of the available categories AND is between characters A and Z  
            //The first condition was written since we needed to make sure that the user chose from the available categories 
            else if (((userInput - 'A') < user.getCategories().size()) && (userInput >= 'A' && userInput <= 'Z')) {
                //Set repeat to false
                //do-while loop
                do {
                    //Defining and integer and initializing the variable to be the index of the chosen category the user chose
                    int indexOfCategory = (userInput - 'A');
                    //Printing out the budgets limit of the chosen category
                    System.out.println("\n------------------------------------------------------------");
                    System.out.println("You chose " + user.getCategories().get(indexOfCategory).getCategoryName() + " category");
                    System.out.println("------------------------------------------------------------");
                    System.out.println("The Minimum Budget is: " + user.getCategories().get(indexOfCategory).getMinBudget() + "AED");
                    System.out.println("The Maximum Budget is: " + user.getCategories().get(indexOfCategory).getMaxBudget() + "AED");
                    //A menu for the user to udpate the category name, minimum budget, or maximum budget
                    System.out.println("""
                               Do you want to:
                               (R) Rename the category
                               (I) Update the minimum budget
                               (A) Update the maximum budget
                               (E) Exit to choose another category""");
                    System.out.print("Select: ");
                    //Taking the user input as char and converting it to upper case
                    char userUpdateCategory = input.next().toUpperCase().charAt(0);
                    //Swtich statement
                    switch (userUpdateCategory) {
                        //In case if the user chose to rename thei category
                        case 'R':
                            boolean found;
                            String name;
                            do {
                                System.out.print("\nUpdate category name: ");
                                //Taking the user input as a String
                                input.nextLine();
                                name = input.nextLine();
                                found = false;
                                for (int i = 0; i < user.getCategories().size(); i++) {
                                    if (name.equalsIgnoreCase(user.getCategories().get(i).getCategoryName())) {
                                        System.out.print("\n\t!--Error: This category name already exists--!\n\nEnter another name:");
                                        found = true;
                                    }
                                }
                            } while (found);

                            //Setting the new name of the category
                            //Updating the name in the list of categories of the user
                            user.getCategories().get(indexOfCategory).setCategoryName(name);
                            repeat = false;
                            start = false;
                            //Break the case
                            break;
                        //In case if the user chose to uodate the minimum budget    
                        case 'I':
                            //A method will be called to check if the updated value is valid to be a minimum budget
                            minBudget = checkingInputValidation("\nUpdate Minimum Budget: ", true);
                            //If the value is valid, then the new minimum budget will be updated in the list of minimum budgets for the user
                            user.getCategories().get(indexOfCategory).setMinBudget(minBudget);
                            repeat = false;
                            start = false;
                            //Break the case
                            break;
                        //In case if the user chose ti update the maximum budget
                        case 'A':
                            //A method will be called to check if the updated value is valid to be a maximum budget
                            maxBudget = checkingInputValidation("\nUpdate Maximum Budget: ", false);
                            //If the value is valid, then the new maximum budget will be updated in the list of maximum budgets for the user
                            user.getCategories().get(indexOfCategory).setMaxBudget(maxBudget);
                            repeat = false;
                            start = false;
                            //Break the case
                            break;
                        //In case if the user chose to exit the current category    
                        case 'E':
                            //The user will exit from the category and start to the beginning when the menu of other categories is shown
                            start = true;
                            repeat = false;
                            //Break the case
                            break;
                        //In case if the user did not choose any of the options    
                        default:
                            //The repeat will be set to true, meaning that the menu of updates will be shown to the user again in order for them to choose
                            repeat = true;
                            //A message will appear to the user
                            System.out.println("\n\t!--Error: you did not choose form the options--!\n");
                    }
                    //If the (repeat) was false, meaning that the user sucessfully updated the category name, minimum budget or maximum budget
                    boolean updatedSuccessfullyMessage = userUpdateCategory == 'R' || userUpdateCategory == 'A' || userUpdateCategory == 'I';
                    if (updatedSuccessfullyMessage) {
                        //This message will only print if the user either chose to update the category name, minimum budget, or maximum budget
                        System.out.println("\n\t*---- Set/Updated successfully! ----*\n");
                    }

                } while (repeat);
            } else {
                //Else if the user did not choose any of the categories provided or to create a category
                System.out.println("\n\t!--Error: You did not choose from the options--!");
                //The method will be called again to show the menu of available categories
                start = true;
                repeat = false;
            }
        } while (start);

    }

    //Setters
    protected void setCategoryName(String name) {
        categoryName = name;
    }

    protected void setMinBudget(double min) {
        minBudget = min;
    }

    protected void setMaxBudget(double max) {
        maxBudget = max;
    }

    //Getters
    protected String getCategoryName() {
        return categoryName;
    }

    protected double getMinBudget() {
        return minBudget;
    }

    protected double getMaxBudget() {
        return maxBudget;
    }

    //Overriding the toString method of category, where when the category object is being called, the name of the category will only be shown
    @Override
    public String toString() {
        return "Name: " + getCategoryName() + " MinBudget: " + getMinBudget() + " MaxBudget: " + getMaxBudget();
    }

}
