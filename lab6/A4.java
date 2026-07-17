 class Bank_Account {

    // Data members
    private int accountNo;
    private String userName;
    private String email;
    private String accountType;
    private double accountBalance;

    // Constructor to initialize the account details
    public Bank_Account(int accountNo, String userName, String email, String accountType, double accountBalance) {
        this.accountNo = accountNo;
        this.userName = userName;
        this.email = email;
        this.accountType = accountType;
        this.accountBalance = accountBalance;
    }

    // Method to get account details (returns account details as a String)
    public String getAccountDetails() {
        return "Account Number: " + accountNo + "\n" +
               "User Name: " + userName + "\n" +
               "Email: " + email + "\n" +
               "Account Type: " + accountType + "\n" +
               "Account Balance: " + accountBalance;
    }

    // Method to display account details on the console
    public void displayAccountDetails() {
        System.out.println(.getAccountDetails());
    }

    // Main method for testing the Bank_Account class
    public class A4{
    public static void main(String[] args) {
        // Creating an instance of Bank_Account
        Bank_Account account1 = new Bank_Account(12345, "meet", "meet@gmail", "Savings", 50000.75);
         Bank_Account account2 = new Bank_Account(12347, "dishant", "dishant@gmail", "Savings", 40000.75);
        // Displaying account details
        account.displayAccountDetails();
    }
}}
