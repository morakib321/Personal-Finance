<h1>BudgetMaster – Personal Finance Manager</h1>

<p><strong>BudgetMaster</strong> is a simple console-based banking and budgeting system written in Java. 
It helps users create accounts, record transactions, track budgets, and generate financial reports. 
The project was developed for <strong>CSC301</strong> as part of a university course.</p>

<hr>

<h2>Overview</h2>
<p>
This system simulates a personal finance manager where users can:
</p>

<ul>
  <li>Create and manage multiple types of accounts (Current, Savings, Investments, Emergency, etc.)</li>
  <li>Record and update transactions such as income, expenses, transfers, and purchases</li>
  <li>Set and monitor budget limits for spending categories</li>
  <li>Track progress towards financial goals</li>
  <li>Generate detailed financial reports (monthly, quarterly, yearly)</li>
  <li>Use a built-in <strong>Emergency ChatBot</strong> to quickly create an emergency fund account</li>
</ul>

<hr>

<h2>Project Structure</h2>

<pre>
BankingSystem/
│
├── Account.java
├── BudgetMaster.java
├── Buy.java
├── Category.java
├── CurrentAccount.java
├── EmergencyChatBot.java
├── EmergencyFundsAccount.java
├── Expense.java
├── FinancialGoal.java
├── GenerateFinancialReport.java
├── Income.java
├── InvestmentsAccount.java
├── NegativeValueException.java
├── SavingsAccount.java
├── Transaction.java
├── Transfer.java
├── UpdateTransaction.java
└── User.java
</pre>

<p>Each class plays a specific role in managing user accounts, handling transactions, and generating reports.</p>

<hr>

<h2>How to Run</h2>

<ol>
  <li>Clone this repository:
    <pre><code>git clone https://github.com/yourusername/BudgetMaster.git</code></pre>
  </li>
  <li>Open the project in your preferred Java IDE (IntelliJ, Eclipse, VS Code, etc.)</li>
  <li>Run the <code>BudgetMaster.java</code> file</li>
  <li>Follow the on-screen instructions from the console menu</li>
</ol>

<hr>

<h2>Example Menu</h2>

<pre>
------------------------------------------------------------
Personal Finance Manager System (BudgetMaster™), Fall 24-25
------------------------------------------------------------
1. Create a new account and check accounts information
2. Log a new transaction (Income, Expense, Transfer, etc.)
3. Update transaction details (amount, category, date, notes, etc.)
4. Set or update budget limits for various categories
5. Track progress towards budget goals and financial objectives
6. Generate financial reports (monthly, quarterly, annual, etc.)
7. ChatBot For Creating an Emergency Account
0. Exit
------------------------------------------------------------
Your Choice (0, 1, 2, 3, 4, 5, 6, 7):
</pre>

<hr>

<h2>Technologies Used</h2>
<ul>
  <li>Java (JDK 17 or later)</li>
  <li>Scanner for console input</li>
  <li>Exception handling and object-oriented design</li>
</ul>

<hr>

<h2>Future Improvements</h2>
<ul>
  <li>Add data persistence (file or database storage)</li>
  <li>Integrate a GUI for easier interaction</li>
  <li>Improve the chatbot with natural responses</li>
  <li>Include visual financial summaries (charts, graphs)</li>
</ul>

<hr>

