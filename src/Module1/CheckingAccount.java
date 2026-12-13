package Module1;

/**
 * Subclass of BankAccount that adds an interest rate and allows overdraft
 * withdrawals, charging a flat fee whenever a withdrawal exceeds the balance.
 */
public class CheckingAccount extends BankAccount {

    private static final double OVERDRAFT_FEE = 30.00;

    private double interestRate;

    public CheckingAccount(String firstName, String lastName, int accountID, double interestRate) {
        super(firstName, lastName, accountID);
        this.interestRate = interestRate;
    }

    // IMPROVED: withdrawal() is now overridden so every checking withdrawal goes through
    // processWithdrawal(). Code can no longer call the inherited withdrawal() to overdraw
    // the account without paying the overdraft fee.
    /** Routes any direct withdrawal through the overdraft rules. */
    @Override
    public void withdrawal(double amount) {
        processWithdrawal(amount);
    }

    /**
     * Withdraws the requested amount. If the amount exceeds the current balance,
     * the withdrawal is still allowed, a $30 overdraft fee is assessed, and the
     * resulting negative balance is displayed.
     */
    public void processWithdrawal(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal rejected: amount must be greater than zero.");
            return;
        }

        boolean overdraft = amount > getBalance();
        // IMPROVED: calls super.withdrawal() to change the balance, so the overridden
        // withdrawal() above doesn't loop back into this method.
        super.withdrawal(amount);

        if (overdraft) {
            super.withdrawal(OVERDRAFT_FEE);
            System.out.println("Overdraft: a " + formatCurrency(OVERDRAFT_FEE) + " fee has been assessed.");
            System.out.println("New balance (including fee): " + formatCurrency(getBalance()));
        } else {
            System.out.println("Withdrew " + formatCurrency(amount)
                    + ". New balance: " + formatCurrency(getBalance()));
        }
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    /** Displays all superclass attributes plus the interest rate. */
    public void displayAccount() {
        accountSummary();
        System.out.printf("Interest Rate:  %.2f%%%n", interestRate);
    }
}
