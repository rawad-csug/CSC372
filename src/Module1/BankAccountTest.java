package Module1;

/**
 * Test class for BankAccount and CheckingAccount.
 * Each test case is labeled so its output can be captured separately.
 */
public class BankAccountTest {

    public static void main(String[] args) {

        // Test 1: Base BankAccount - constructor starts at zero, setters, deposit, withdrawal
        printHeader("Test 1: BankAccount deposit and withdrawal");
        BankAccount savings = new BankAccount();
        savings.setFirstName("Jordan");
        savings.setLastName("Ellis");
        savings.setAccountID(1001);
        System.out.println("Starting balance: " + BankAccount.formatCurrency(savings.getBalance()));
        savings.deposit(500.00);
        savings.withdrawal(125.50);
        savings.accountSummary();

        // Test 2: CheckingAccount - withdrawal within available balance (no fee)
        printHeader("Test 2: Checking withdrawal within balance");
        CheckingAccount checking = new CheckingAccount("Maya", "Torres", 2001, 1.25);
        checking.deposit(200.00);
        checking.processWithdrawal(50.00);
        checking.displayAccount();

        // Test 3: CheckingAccount - overdraft withdrawal (fee assessed, negative balance)
        printHeader("Test 3: Checking overdraft withdrawal");
        checking.processWithdrawal(175.00);
        checking.displayAccount();

        // Test 4: Withdrawal exactly equal to balance (boundary - no fee)
        printHeader("Test 4: Withdrawal equal to balance");
        CheckingAccount exact = new CheckingAccount("Sam", "Patel", 2002, 0.75);
        exact.deposit(100.00);
        exact.processWithdrawal(100.00);
        exact.displayAccount();

        // Test 5: Invalid amounts are rejected and balance is unchanged
        printHeader("Test 5: Invalid deposit and withdrawal amounts");
        CheckingAccount invalid = new CheckingAccount("Lee", "Nguyen", 2003, 2.00);
        invalid.deposit(80.00);
        invalid.deposit(-20.00);
        invalid.processWithdrawal(0);
        invalid.processWithdrawal(-15.00);
        invalid.displayAccount();

        // IMPROVED: Test 6 - calling withdrawal() directly on a CheckingAccount, even through
        // a BankAccount reference, still charges the $30 overdraft fee.
        // Expected: $60.00 - $100.00 - $30.00 fee = -$70.00
        printHeader("Test 6: Direct withdrawal() call still charges the overdraft fee");
        BankAccount direct = new CheckingAccount("Alex", "Kim", 2004, 1.50);
        direct.deposit(60.00);
        direct.withdrawal(100.00);
        ((CheckingAccount) direct).displayAccount();
    }

    private static void printHeader(String title) {
        System.out.println();
        System.out.println("===== " + title + " =====");
    }
}
