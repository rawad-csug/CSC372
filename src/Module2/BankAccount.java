package Module2;

/**
 * CSC372-1 - Module 2 Critical Thinking
 * Represents a simple bank account that tracks a balance and
 * supports deposits and withdrawals with basic validation.
 */
public class BankAccount {

    private double balance;

    /**
     * Creates an account with a starting balance.
     *
     * @param initialBalance the opening balance (zero or greater)
     */
    public BankAccount(double initialBalance) {
        if (!Double.isFinite(initialBalance) || initialBalance < 0) {
            throw new IllegalArgumentException("Starting balance cannot be negative.");
        }
        balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    /**
     * Adds funds to the account.
     *
     * @param amount the amount to deposit (must be positive)
     */
    public void deposit(double amount) {
        validateAmount(amount);
        balance += amount;
    }

    /**
     * Removes funds from the account if enough money is available.
     *
     * @param amount the amount to withdraw (must be positive)
     */
    public void withdraw(double amount) {
        validateAmount(amount);
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds for this withdrawal.");
        }
        balance -= amount;
    }

    /** Rejects zero, negative, and non-numeric (NaN/Infinity) amounts. */
    private static void validateAmount(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
    }
}
