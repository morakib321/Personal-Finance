package BankingSystem;

import java.util.*;
import javax.swing.*;
import java.awt.Color;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;

import java.awt.Font;

public class EmergencyChatBot extends JFrame implements KeyListener {

    public int returnTransactionId(EmergencyFundsAccount emergencyAccount) {
        int transactionID = 0;
        boolean repeat = true;

        while (repeat) {
            repeat = false;
            transactionID = (int) (Math.random() * 9000) + 1000;
            //Loop iterates on each trasnaction of the chosen user account
            for (int i = 0; i < selectedTransferAccount.getTransactions().size(); i++) {
                //Tp check if any transaction ID from the list is the same as the generated one
                if (selectedTransferAccount.getTransactions().get(i).getId() == transactionID) {
                    repeat = true; //There is another transaction that has the same generated ID
                    break;
                }
            }

            for (int i = 0; i < emergencyAccount.getTransactions().size(); i++) {
                //Tp check if any transaction ID from the list is the same as the generated one
                if (emergencyAccount.getTransactions().get(i).getId() == transactionID) {
                    repeat = true; //There is another transaction that has the same generated ID
                    break;
                }
            }
        }

        return transactionID;
    }

    public int returnTransactionIDForEmergency(Account emergencyAccount, Account transferToOrFromAccount) {
        int transactionID = 0;
        boolean repeat = true;

        while (repeat) {
            repeat = false;
            transactionID = (int) (Math.random() * 9000) + 1000;

            // Check transactions in selectedTransferAccount
            for (int i = 0; i < transferToOrFromAccount.getTransactions().size(); i++) {
                if (transferToOrFromAccount.getTransactions().get(i).getId() == transactionID) {
                    repeat = true;
                    break;
                }
            }

            // Check transactions in emergencyAccount
            for (int i = 0; i < emergencyAccount.getTransactions().size(); i++) {
                if (emergencyAccount.getTransactions().get(i).getId() == transactionID) {
                    repeat = true;
                    break;
                }
            }
        }

        return transactionID;
    }
    User user;

    JPanel panel = new JPanel();
    //chat area size
    JTextArea chatArea = new JTextArea(20, 50);
    //text field size
    JTextField input = new JTextField(50);
    //scroll pane where it has the char area and if the text exceesed its size there will be a vertical scroll bar
    JScrollPane scroll = new JScrollPane(
            chatArea,
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
    );

    public EmergencyChatBot(User user) {
        //First message form the bot
        bot("Hi there!");
        //Fo checking if there is an emergency account or not form the user
        if (!hasEmergencyAccount) {
            for (int i = 0; i < user.getUserAccounts().size(); i++) {
                if (user.getUserAccounts().get(i) instanceof EmergencyFundsAccount) {
                    hasEmergencyAccount = true;
                    break;
                }
            }
        }

        //This will onyl be printed if emergency acocunts were found in the user list of accounts
        if (hasEmergencyAccount) {
            bot("Welcome dear user!"
                    + "\n\tYou seem to already have an emergency fund account!"
                    + "\n\tWould you like to update anything from it (type U)"
                    + "\n\tOr do you want to create a new emergency fund account?\n");

        }

        //Initializing the user
        this.user = user;
        //Setting up the frame
        //This is to show the visibility of the frame
        setVisible(true);
        //This is if the user can resize the frame or not.. we set it as false for the user to NOT resize it
        setResizable(false);
        //Setting the size of the frame
        setSize(800, 580);
        //Giving the frame a title
        setTitle("ChatBot for Emergency Account");

        //
        panel.setLayout(null);

        //The input which is the text field where the user can tyoe in some texts
        //Thereofre we made it editable... meaning the user can type on it
        input.setEditable(true);
        //This is for adjusting the position and the size of the input yexy field
        input.setBounds(10, 500, 750, 30);
        //Adding a key listener, the 'this' refers to the key lisetener that is in the class
        input.addKeyListener(this);
        //Setting the font for the input text field
        input.setFont(new Font("Verdana", Font.PLAIN, 15));

        // Set up the chat area (inside scroll pane)
        //The chat area (where the chat between the user and the bot will be shown) will not be editable 
        chatArea.setEditable(false);
        //Setting the font of the chat area
        chatArea.setFont(new Font("Verdana", Font.PLAIN, 15));
        //Setting the position and the size of scroll (the scroll is a JScrollPane that contains the char area and the vertical scroll)
        scroll.setBounds(10, 2, 750, 490);

        //Adding all the components to the panel
        panel.add(scroll);
        panel.add(input);
        //Setting the panel color to pink
        panel.setBackground(Color.PINK);

        //After that...  we add the panel to the frame
        add(panel);
    }

    //Necessery arrays that has a String of the bot responses to the user (depending on the user text)
    private String[] botGreetings = {"Hello! Need any help?", "Hi there! Need any help?", "Greetings! How can I help you?", "What's up! How can I assist you?"};
    private String[] botRespondToEmergency = {
        "It’s great that you’re thinking about an emergency fund. \n\tWhat is your reason of emergency?",
        "I am sorry to hear that... What is your emergency?",
        "I can help you with creating an emergency account!\n\tTell me what is your emergency?"};
    private String[] botRespondToHelp = {
        "No need to worry. I will assist you.\n\tWhat do you want to do?",
        "How can I help you for today?",
        "I will be your assistance bot for today...\n\tWhat do you need to do?"};
    private String[] botRespondReasonEmergency = {
        "I am so sorry to hear that...\n\tBy when do you want to build up this emergency fund?",
        "I will be guiding you to create your emergency account... \n\tWhen do you want to save these funds?"};
    private String[] botRespondTimeLine = {
        "You seem keen to put money aside for emergencies as soon as possible!\n\tA timetable of three months is what I advise.\n\tWe can compute the amount of savings you'll need\n\tto make each month based on this.",
        "Fantastic! Our goal is to assist you in reaching your emergency\n\tfund target within your given months. I'll figure out how much you must save\n\teach month to continue on your track.",
        "Got it! When you build up your emergency fund in a year or more,\n\tyou will have a lot of flexibility.\n\tTogether, we can help you create\n\tan emergency account!",
        "Don't worry! The first thing we should do is figure out how much\n\tmoney you can save each month. I can suggest a timeline once we\n\tknow how much you wish to save."};
    private String[] botResponseToThankYou = {
        "No problem! I am here to help!",
        "You are most welcome! Reach us at any time!",
        "No problem! I hope the best for you!",
        "No problem! If you need anything just go for (Emergency Fund ChatBot)!"

    };
    private String[] botResponseToBye = {
        "Good bye!",
        "Ciao!",
        "See you soon!",
        "Bye bye! Hopw you have a great day!"

    };
    //Necessery arrays that has a String of the possible user texts
    private String[] userGreetings = {"hello", "hey", "hola"};
    private String[] userHelp = {"need a", "help", "assist", "ask"};
    private String[] userEmergency = {"emergency funds", "problem", "issue", "emergency"};
    private String[] userReasonOfEmergency = {"personal", "car", "family",
        "house", "marriage", "surgery", "medicine", "medication", "cat",
        "dog", "animal", "school", "collage", "university", "pay", "tax", "job", "loss",
        "natural", "disaster", "travel", "crisis", "medical", "bill", "urgent",
        "health", "sudden", "repair", "crisis", "security", "pet", "care", "event",
        "unforeseen", "unexpected", "cost", "needs", "accident"};
    private String[] userTimeLine = {"soon", "month", "year"};
    private String[] userThankYou = {"thank", "no"};
    private String[] userBye = {"bye", "goodbye", "see"};

    //Initializing a random object
    private java.util.Random random = new java.util.Random();

    //Initializing necessery boolean, String, Integer, Double and other object types variables
    private boolean askingForMonths = false, askingForYears = false,
            hasEmergencyAccount = false, updatingAccountName = false,
            askingForMonthsUpdate = false, choseToUpdate = false,
            selectingTransferAccount = false,
            specifyingTransferAmount = false, addingFunds = false, creatingNewAccount = false,
            withdrawingFunds = false, transferringFunds = false, addingFundsTransfer = false, withdrawingFundsTransfer = false;
    private boolean creatingNewAccountAfterTimeLine = false;
    private String newAccountName = "";
    private Integer newAccountTimeline = null;
    private Double transferAmount = 0.0;
    private Integer months = null;
    private Account selectedTransferAccount = null;
    EmergencyFundsAccount selectedAccount = null;

    //A method that has the bot responses depeding on the user text
    private void allBotResponses(KeyEvent e) {

        //If the key pressed on the user keyboard is the 'Enter' key
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            //Taking the user text form the text field of input
            String userText = input.getText();
            //Showing the text on the charArea
            addText(">>> You:\t" + userText + "\n");
            //Setting the text field of user input to empty
            input.setText("");

            //Initializing a boolean variable
            boolean found = false;

            //Prompt user to select which account to update (this goes inside allBotResponses where we check hasEmergencyAccount)
            //If the user has an emergency account and he typed 'u'
            if (hasEmergencyAccount && userText.equalsIgnoreCase("u")) {
                bot("Feel free to select the emergency account you want to update!\n\t-------------------------------------------------------");

                //Displaying all the available accounts of emergency to the user
                for (int i = 0; i < user.getUserAccounts().size(); i++) {
                    if (user.getUserAccounts().get(i) instanceof EmergencyFundsAccount) {
                        bot("(" + (char) ('A' + i) + ") " + user.getUserAccounts().get(i).getAccountName());
                    }
                }

                bot("Select the account (by typing the letter) to update...\n");
                //a flag to tell that the user chose to update one of his accounts information
                choseToUpdate = true;
                //
                return;
            }

            //If the user chose an account and he chose to update
            for (int i = 0; i < user.getUserAccounts().size(); i++) {
                //boolean for checking if the account is an emergency account
                boolean isEmergency = user.getUserAccounts().get(i) instanceof EmergencyFundsAccount;
                //this will ony be true if the user chose an account form the options and it is an emergency account
                if (userText.equalsIgnoreCase(String.valueOf((char) ('A' + i))) && choseToUpdate && isEmergency) {
                    selectedAccount = (EmergencyFundsAccount) user.getUserAccounts().get(i);

                    bot("You selected the account: " + selectedAccount.getAccountName() + "\n\t"
                            + "What would you like to update?\n\t"
                            + "(N) Account Name\n\t"
                            + "(T) Emergency Timeline\n\t"
                            + "(F) Add more funds\n\t"
                            + "(W) Withdraw funds\n");
                    return;
                }
            }

            //If the user chose 'n' for updating the name
            if (userText.equalsIgnoreCase("n") && choseToUpdate) {
                bot("Okay! What would you like to name your account?\n");
                updatingAccountName = true;
                return;
                //Else if the user chose 't' to update the timeline
            } else if (userText.equalsIgnoreCase("t") && choseToUpdate) {
                bot("Sure! Please enter the new emergency timeline (in months)\n");
                //A flag to ensure that the user was asked for updating the months 
                askingForMonthsUpdate = true;
                return;
            }// If the user chose 'f' to add more funds
            else if (userText.equalsIgnoreCase("f") && choseToUpdate) {
                bot("How much would you like to add to the account?\n");
                // Set a flag indicating that the user is adding funds
                addingFunds = true;
                return;
            } // If the user chose 'w' to withdraw funds
            else if (userText.equalsIgnoreCase("w") && choseToUpdate) {
                bot("How much would you like to withdraw from the account?\n");
                // Set a flag indicating that the user is withdrawing funds
                withdrawingFunds = true;
                return;
            }

            //If the user wants to add an amount of money in his emergency account
            if (addingFunds) {
                try {
                    //A method to check if the number is right or not
                    double amountToAdd = Double.parseDouble(userText); // Convert user input to a double
                    if (amountToAdd <= 0) {
                        bot("Please enter a valid amount greater than 0.");
                    } else {
                        bot("From which account would you like to transfer funds?");
                        // Display available accounts to transfer from (Current, Savings, etc.)
                        for (int i = 0; i < user.getUserAccounts().size(); i++) {
                            boolean isNotCurrent = !(user.getUserAccounts().get(i).equals(selectedAccount));
                            if (isNotCurrent) {
                                bot("(" + (char) ('A' + i) + ") " + user.getUserAccounts().get(i).getAccountName() + "\n");
                            }
                        }

                        // Set flags for transfer selection
                        transferAmount = amountToAdd;
                        transferringFunds = true;
                        addingFunds = false;  // Reset this flag
                        addingFundsTransfer = true;
                    }
                } catch (NumberFormatException ex) {
                    bot("Please enter a valid number.");
                }
                return;
            }
            //If the user chose to withdraw from his emergency account
            if (withdrawingFunds) {
                try {

                    double amountToWithdraw = Double.parseDouble(userText);
                    if (amountToWithdraw <= 0 || amountToWithdraw > selectedAccount.getBalance()) {
                        bot("Please enter a valid amount that is within the account balance.");
                    } else {
                        bot("To which account would you like to transfer the funds?");
                        // Display available accounts to transfer to (Current, Savings, etc.)
                        for (int i = 0; i < user.getUserAccounts().size(); i++) {
                            boolean isNotCurrent = !(user.getUserAccounts().get(i).equals(selectedAccount));
                            if (isNotCurrent) {
                                bot("(" + (char) ('A' + i) + ") " + user.getUserAccounts().get(i).getAccountName());
                            }
                        }
                        //Set flags for transfer selection
                        transferAmount = amountToWithdraw;
                        withdrawingFunds = false;  //Reset this flag
                        transferringFunds = true;  //Enable transfer operation
                        withdrawingFundsTransfer = true;
                    }
                } catch (NumberFormatException ex) {
                    bot("Please enter a valid number.");
                }
                return;
            }
            //If the user wants to transfer money to his account
            if (transferringFunds) {
                //Iterates through each account
                for (int i = 0; i < user.getUserAccounts().size(); i++) {
                    //boolean that will be used for not shoing the current account as an option
                    boolean isNotCurrent = !(user.getUserAccounts().get(i).equals(selectedAccount));
                    //If the user chose an account and it is not the current account 
                    if (userText.equalsIgnoreCase(String.valueOf((char) ('A' + i))) && isNotCurrent) {
                        //We assign that account to a variable
                        Account sourceOrDestinationAccount = user.getUserAccounts().get(i);
                        //If the user chose to add funds toi his emergency account
                        if (addingFundsTransfer) {
                            //If the chosen account that will be taken money from has more balance than the specified amount
                            if (sourceOrDestinationAccount.getBalance() >= transferAmount) {
                                //Then we deduct an amount from the source account
                                sourceOrDestinationAccount.setBalance(sourceOrDestinationAccount.getBalance() - transferAmount);
                                //And add that amount to the balance of the emergency chosen account
                                selectedAccount.setBalance(selectedAccount.getBalance() + transferAmount);
                                //A method to generate the transaction ID where it should be unique
                                int transactionID = returnTransactionIDForEmergency(selectedAccount, sourceOrDestinationAccount);
                                //Assigning a transaction object for oth accounts
                                Transaction newTransactionFromAccount = new Transaction(transactionID, "Transfer Out", transferAmount, (new java.util.Date()), "For emergency funds");
                                Transaction newTransactionToAccount = new Transaction(transactionID, "Transfer In", transferAmount, (new java.util.Date()), "For emergency funds");
                                //Then adding them to the acocunts transaction arraylist
                                selectedAccount.getTransactions().add(newTransactionToAccount);
                                sourceOrDestinationAccount.getTransactions().add(newTransactionFromAccount);
                                //Message for the user
                                bot("Successfully added " + transferAmount + "AED to the emergency fund from " + sourceOrDestinationAccount.getAccountName() + "\n\tWould you like to update anything else?\n");
                                //Resetting the flag
                                addingFundsTransfer = false;
                            } else {
                                //If the amount is insufficient
                                bot("Insufficient funds in the source account!\n\tTry to add an amountfrom the source account!\n");
                            }
                            //Else if the user chose to withdraw from his emergency account
                        } else if (withdrawingFundsTransfer) {
                            //Checks if the amount is suitable from the emrgency selected acoount
                            if (selectedAccount.getBalance() >= transferAmount) {
                                //Deduct the amount from the emergency account
                                selectedAccount.setBalance(selectedAccount.getBalance() - transferAmount);
                                //Add that ammount to the destination account
                                sourceOrDestinationAccount.setBalance(sourceOrDestinationAccount.getBalance() + transferAmount);
                                //Generating the transaction ID
                                int transactionID = returnTransactionIDForEmergency(selectedAccount, sourceOrDestinationAccount);
                                //Assigning the transaction objects
                                Transaction newTransactionFromAccount = new Transaction(transactionID, "Transfer Out", transferAmount, (new java.util.Date()), "For emergency funds");
                                Transaction newTransactionToAccount = new Transaction(transactionID, "Transfer In", transferAmount, (new java.util.Date()), "For emergency funds");
                                //Adding the Transations to the arraylist of both accounts
                                selectedAccount.getTransactions().add(newTransactionFromAccount);
                                sourceOrDestinationAccount.getTransactions().add(newTransactionToAccount);
                                //Display a message to the user
                                bot("Successfully withdrew " + transferAmount + "AED from the emergency fund and added it to " + sourceOrDestinationAccount.getAccountName());
                                //Resetting the flag
                                withdrawingFundsTransfer = false;
                            } else {
                                //If the amount is insufficient this will show to the user
                                bot("Insufficient funds in the emergency account!\n");

                            }
                        }

                        // Reset flags
                        transferringFunds = false;
                        choseToUpdate = false;
                        return;
                    }
                }
                bot("Please select a valid account.");
            }

            //If the user chose to update the name
            if (updatingAccountName) {
                //Setting the new name for the account
                selectedAccount.setAccountName(userText);
                //Showing the new name to the user
                bot("The account name has been updated to: " + userText + "\n\tWould you like to update anything else (type U)?\n");
                //Resetting the boolean value
                updatingAccountName = false;
                //return (similar to break... kind of... but this is used for non-loop algorithm)
                return;
            }

            if (creatingNewAccountAfterTimeLine) {
                // This block deals with months or years input for the timeline
                if (askingForMonths || (askingForYears)) {
                    Integer toInteger = (askingForMonths) ? checkIfMonth(userText) : checkIfYear(userText);

                    if (toInteger != null) {
                        //Assigning the timeline to a variable
                        newAccountTimeline = toInteger;
                        //Showing a mesage to the user
                        bot("Okey! All set for the timeline.\n\tWhat name would you like to give for your account?\n");

                        //Resetting the flags for timeline input
                        askingForMonths = false;
                        askingForYears = false;
                        creatingNewAccountAfterTimeLine = false;

                        //Setting the new account name to null 
                        newAccountName = null;
                        return; //Exitting here to wait for the user's response (the account name)
                    } else {
                        bot("Oops! Please enter a valid number for the months or years!\n");
                        return;
                    }
                }
            }

            //This section handles capturing the new account name after the timeline is set
            if (newAccountName == null) {
                //Capture the account name from user input
                newAccountName = userText;
                //Display to the user
                bot("Your new emergency account is: " + newAccountName + "\n\t"
                        + "What account would you like to transfer from?");

                //Display the list of available accounts for transferring (excluding the emergency accounts)
                for (int i = 0; i < user.getUserAccounts().size(); i++) {
                    boolean isEmergency = user.getUserAccounts().get(i) instanceof EmergencyFundsAccount;
                    if (!isEmergency) {
                        bot("" + (char) ('A' + i) + ") " + user.getUserAccounts().get(i).getAccountName());
                    }
                }

                //A flag for selecting the transfer account
                selectingTransferAccount = true;
                return;
            }

            //Handle the selection of transfer account after naming the emergency fund
            if (selectingTransferAccount) {
                //Iterates through all accounts
                for (int i = 0; i < user.getUserAccounts().size(); i++) {
                    //Boolean to chedck if the account is an EmergencyFundsAccount
                    boolean isEmergency = user.getUserAccounts().get(i) instanceof EmergencyFundsAccount;
                    //if the user selected from the provided accounts and it is not an emergency account
                    if (userText.equalsIgnoreCase(String.valueOf((char) ('A' + i))) && !isEmergency) {
                        //Assign the account to a variable
                        selectedTransferAccount = user.getUserAccounts().get(i); // Capture the selected account
                        //Display the message to the user
                        bot("Great! You have selected: " + selectedTransferAccount.getAccountName() + ".\n\tNow please specify the amount to transfer:\n");
                        selectingTransferAccount = false; // Reset flag for account selection
                        specifyingTransferAmount = true;  // Now we expect the amount input
                        return;
                    }
                }

                //If the user input doesn't match any accounts, prompt again
                bot("Oops! It seems like you selected something else.\n\tPlease select one of the provided accounts!\n");
                return; // Keep asking for valid account selection
            }

            //If the user chose to update the months
            if (askingForMonthsUpdate) {
                //Checking if what the user input is a number or not (for months)
                Integer monthsUpdate = checkIfMonth(userText);
                //If the value returned was not a null... meaning the user input a correct value
                if (monthsUpdate != null) {
                    //This is to update the timeline 
                    selectedAccount.setTimeline(monthsUpdate);
                    //Sending a message to the user
                    bot("The timeline has been updated to: " + monthsUpdate + " months.\n\tWould you like to update anything else?\n");
                }
                //The flag is being resetted again to false
                askingForMonthsUpdate = false;
                //return... similar to break but it is used for non-loop algorithms
                return;
            }

            //A boolean flag...
            //If it was true it means that we asked the user for the number of months they want for their funds to be kept
            if (askingForMonths) {
                //Calling a method to check if the user did input a number of not
                //Which will return am integer value
                months = checkIfMonth(userText);
                //However, if the returned values was a null... Meaning that the user did not input a value
                if (months != null) {
                    //Then we set the flag again to false
                    askingForMonths = false;
                }
                return;
            }

            if (askingForYears) {
                //Calling a method to check if the user did input a number of not
                //Which will return am integer value
                Integer YearsToMonths = checkIfYear(userText);
                //However, if the returned values was a null... Meaning that the user did not input a value
                if (YearsToMonths != null) {
                    //Then we set the flag again to false
                    askingForYears = false;
                }
                return;
            }

            if (specifyingTransferAmount) {
                try {
                    transferAmount = Double.parseDouble(userText); // Parse the transfer amount
                    if (transferAmount > 0 && transferAmount <= selectedTransferAccount.getBalance()) {
                        //Deduct the amount form the source account
                        selectedTransferAccount.setBalance(selectedTransferAccount.getBalance() - transferAmount); // Withdraw from the selected account
                        //Display message to the user
                        bot("Your new emergency fund account has been created!\n\tAccount name: " + newAccountName
                                + "\n\twith a timeline of " + newAccountTimeline + " months,\n\t and AED" + transferAmount + " transferred.\n");
                        //Initialize variables
                        int newAccountId = 0;
                        boolean repeat = true;

                        while (repeat) {
                            repeat = false;
                            //Generating an ID
                            newAccountId = (int) (Math.random() * 9000) + 1000;
                            //For loop i terates on each transaction from the chosen account of the user
                            for (int i = 0; i < user.getUserAccounts().size(); i++) {
                                //Checks if there is any id in the list of accounts that is the same as the generated one
                                if (user.getUserAccounts().get(i).getId() == newAccountId) {
                                    repeat = true; //There is another transaction that has the same generated ID
                                    break;
                                }
                            }
                        }

                        //Creating the emergency funds account object with the timline and amount of transfer
                        EmergencyFundsAccount newAccount
                                = new EmergencyFundsAccount(newAccountId, transferAmount, newAccountName, "Emergency Fund", new ArrayList<>(), newAccountTimeline);
                        //This is to generate a unique transaction id
                        int transactionID = returnTransactionId(newAccount);
                        //Creating new transaction objects  for the transactions
                        Transaction newTransaction = new Transaction(transactionID, "Transfer Out", transferAmount, (new java.util.Date()), "For emergency funds");
                        Transaction newTransactionNewAccount = new Transaction(transactionID, "Transfer In", transferAmount, (new java.util.Date()), "For emergency funds");
                        //Adding the trasnactions for the accounts arraylist
                        selectedTransferAccount.getTransactions().add(newTransaction);
                        newAccount.getTransactions().add(newTransactionNewAccount);
                        user.addAccount(newAccount); // Add new account to user's account list

                        // Reset flags and variables
                        newAccountName = "";
                        newAccountTimeline = null;
                        selectedTransferAccount = null; // Reset transfer account
                        specifyingTransferAmount = false; // Reset amount specification
                        bot("Yay! You have created a new emergency account!\n");
                        return;
                    } else {
                        bot("Sorry! But I guess you do not have enough balance from\n\tthe selected account to transfer from!\n\tTry to add an amount to your account!\n");
                        return; // Prompt again for a valid amount
                    }
                } catch (NumberFormatException ex) {
                    bot("Uh oh! Invalid input! Try to put a number since money is in numbers...\n\tNot letters!\n");
                    return; // Prompt again for a valid amount

                }
            }

            //This is for when chatting with the bot
            for (int i = 0; i < userGreetings.length && !found; i++) {
                if (userText.toLowerCase().contains(userGreetings[i])) {
                    found = true;
                    //This random will generate random integer values from 0 till the length-1
                    String greeting = botGreetings[random.nextInt(botGreetings.length)];
                    bot(greeting + "\n");
                    //Exit the loop if a match is found
                    break;
                }
            }

            for (int i = 0; i < userHelp.length && !found; i++) {
                if (userText.toLowerCase().contains(userHelp[i])) {
                    found = true;
                    //This random will generate random integer values from 0 till the length-1
                    String helpRespond = botRespondToHelp[random.nextInt(botRespondToHelp.length)];
                    bot(helpRespond + "\n");
                    break; // Exit the loop if a match is found
                } else if (userText.toLowerCase().contains(userEmergency[i])) {
                    found = true;
                    //This random will generate random integer values from 0 till the length-1
                    String EmergencyRespond = botRespondToEmergency[random.nextInt(botRespondToEmergency.length)];
                    bot(EmergencyRespond + "\n");
                    //Exit the loop if a match is found
                    break;
                }
            }

            for (int i = 0; i < userReasonOfEmergency.length && !found; i++) {
                if (userText.toLowerCase().contains(userReasonOfEmergency[i])) {
                    found = true;
                    //This random will generate random integer values from 0 till the length-1
                    String botRespond = botRespondReasonEmergency[random.nextInt(botRespondReasonEmergency.length)];
                    bot(botRespond + "\n");
                    // Exit the loop if a match is found
                    break;
                }
            }

            for (int i = 0; i < userTimeLine.length && !found; i++) {
                if (userText.toLowerCase().contains(userTimeLine[i])) {
                    found = true;
                    String botRespond = null;

                    if (userTimeLine[i].equals("soon")) { //Soon which is going to be 3 months
                        botRespond = botRespondTimeLine[0] + "\n\tCan you specify the months?";
                        askingForMonths = true; //This will be a flag that tells if we went through here.. Where we asked the user the specific months for funding

                    } else if (userTimeLine[i].equals("month")) {
                        botRespond = botRespondTimeLine[1] + "\n\n\tSince I am a MiniBot... I couldn't capture the months you wanted for\n\tsaving the emergency funds...\n\tCan you please specify the months for saving your fund?";
                        askingForMonths = true;
                    } else if (userTimeLine[i].equals("year")) {//maybe if the user said 1 year.. it will be 12 months... if it was 2 years... multipky that by 12... and so
                        botRespond = botRespondTimeLine[2] + "\n\tWould you confirm the number of years?";
                        askingForYears = true;
                    }

                    bot(botRespond + "\n");
                    creatingNewAccountAfterTimeLine = true;
                    break;
                }
            }

            for (int i = 0; i < userThankYou.length && !found; i++) {
                //checks if the user saud anything form the list of possible sayings to thank you
                if (userText.toLowerCase().contains(userThankYou[i])) {
                    found = true;
                    String greeting = botResponseToThankYou[random.nextInt(botResponseToThankYou.length)];
                    bot(greeting + "\n");
                    break;
                }
            }

            for (int i = 0; i < userBye.length && !found; i++) {
                if (userText.toLowerCase().contains(userBye[i])) {
                    found = true;
                    String greeting = botResponseToBye[random.nextInt(botResponseToBye.length)];
                    bot(greeting + "\n");
                    break;
                }
            }

            if (!found) {
                bot("Sorry... I didn't understand what you are saying!\n");
            }

        }
    }

    public Integer checkIfMonth(String userMonths) {
        Integer userMonthInInteger = null;

        try {
            //converting to an integer
            userMonthInInteger = Integer.parseInt(userMonths);
            //if the number is between the number of months
            if (userMonthInInteger > 0 && userMonthInInteger <= 12) {
                bot("All set! You have set " + userMonthInInteger + " months as your timeline!");
                //if not
            } else {
                bot("Sorry... But you have to enter a valid positive number for months!\n");
                userMonthInInteger = null;
            }
        } catch (NumberFormatException ex) {
            //if the input was not a number
            userMonthInInteger = null;
            bot("Sorry but maybe what you wrote was not a number...\n\tPlease only specify the number of months!\n");
        }

        return userMonthInInteger;
    }

    public Integer checkIfYear(String userYears) {
        Integer userYearInInteger = null;
        Integer userYearToMonths = null;
        try {
            //converting string to integer
            userYearInInteger = Integer.parseInt(userYears);
            //multiply it by 12 which is 12 months
            userYearToMonths = userYearInInteger * 12;
            //checks if the value is more than 0
            if (userYearInInteger > 0) {
                bot("All set! You have set " + userYearToMonths + " months as your timeline!");
            } else {
                //if it wasnt more than 0
                userYearToMonths = null;
                bot("Sorry... But you have to enter a valid positive number for years!\n\tTry typing 'soon'.. press Enter... then the number of years!\n");
            }
            //if the input of the user was not a number
        } catch (NumberFormatException ex) {
            userYearToMonths = null;
            bot("Sorry but maybe what you wrote was not a number...\n\tPlease only specify the number of years!\n");
        }

        return userYearToMonths;
    }

    private void bot(String botMessage) {
        addText(">>> Bot:\t" + botMessage + "\n");
    }

    //methods shold be overriden form the interface
    @Override
    public void keyPressed(KeyEvent e) {
        allBotResponses(e);
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    public void addText(String str) {
        chatArea.append(str); // Append text instead of setting it
    }
}
