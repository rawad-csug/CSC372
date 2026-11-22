package Module1;

/**
 * Superclass representing a basic bank account.
 * Stores the account holder's name, an account ID, and the current balance.
 */
public class BankAccount {

    private String firstName;
    private String lastName;
    private int accountID;
    private double balance;

    /** Default constructor: every new account starts with a zero balance. */
    public BankAccount() {
        balance = 0.0;
    }

    /** Convenience constructor that sets the owner details; balance still starts at zero. */
    public BankAccount(String firstName, String lastName, int accountID) {
        this();
        this.firstName = firstName;
        this.lastName = lastName;
        this.accountID = accountID;
    }

    /** Adds a positive amount to the balance. */
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit rejected: amount must be greater than zero.");
            return;
        }
        balance += amount;
    }

    /** Subtracts a positive amount from the balance. */
    public void withdrawal(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal rejected: amount must be greater than zero.");
            return;
        }
        balance -= amount;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAccountID() {
        return accountID;
    }

    public void setAccountID(int accountID) {
        this.accountID = accountID;
    }

    public double getBalance() {
        return balance;
    }

    /** Prints all account information. */
    public void accountSummary() {
        System.out.println("Account Holder: " + firstName + " " + lastName);
        System.out.println("Account ID:     " + accountID);
        System.out.println("Balance:        " + formatCurrency(balance));
    }

    /** Formats a dollar amount, placing the minus sign before the dollar sign (e.g., -$25.00). */
    protected static String formatCurrency(double amount) {
        String formatted = String.format("$%,.2f", Math.abs(amount));
        return amount < 0 ? "-" + formatted : formatted;
    }
}