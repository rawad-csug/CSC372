package Module2;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.text.NumberFormat;

/**
 * CSC372-1 - Module 2 Critical Thinking
 * A simple GUI that collects a starting balance, lets the user deposit
 * and withdraw funds, displays the balance in a JPanel (updated after
 * every deposit or withdrawal and when the Show Balance button is
 * selected), and shows the remaining balance before the program exits.
 */
public class BankBalanceGUI extends JFrame implements ActionListener {

    private static final String TITLE = "Bank Balance Application";
    private static final NumberFormat CURRENCY = NumberFormat.getCurrencyInstance();

    private final BankAccount account;
    private final JTextField amountField = new JTextField(10);
    private final JLabel balanceLabel = new JLabel("Select \"Show Balance\" to view your balance.", SwingConstants.CENTER);
    private final JLabel statusLabel = new JLabel(" ", SwingConstants.CENTER);
    private final JButton depositButton = new JButton("Deposit");
    private final JButton withdrawButton = new JButton("Withdraw");
    private final JButton showBalanceButton = new JButton("Show Balance");
    private final JButton exitButton = new JButton("Exit");

    public BankBalanceGUI(BankAccount account) {
        super(TITLE);
        this.account = account;

        // Row for entering a deposit or withdrawal amount
        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Amount: $"));
        inputPanel.add(amountField);

        // Row of buttons, each registered with this ActionListener
        JPanel buttonPanel = new JPanel();
        for (JButton button : new JButton[] {depositButton, withdrawButton, showBalanceButton, exitButton}) {
            button.addActionListener(this);
            buttonPanel.add(button);
        }

        // Main panel that holds the balance display, input, buttons, and status
        JPanel mainPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainPanel.add(balanceLabel);
        mainPanel.add(inputPanel);
        mainPanel.add(buttonPanel);
        mainPanel.add(statusLabel);
        add(mainPanel);

        // Route the window's close button through the same exit logic
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                exitApplication();
            }
        });

        pack();
        setLocationRelativeTo(null);
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        Object source = event.getSource();
        if (source == showBalanceButton) {
            updateBalanceLabel();
        } else if (source == exitButton) {
            exitApplication();
        } else {
            processTransaction(source == depositButton);
        }
    }

    /** Reads the amount field and applies a deposit or withdrawal. */
    private void processTransaction(boolean isDeposit) {
        try {
            double amount = Double.parseDouble(amountField.getText().trim());
            if (isDeposit) {
                account.deposit(amount);
            } else {
                account.withdraw(amount);
            }
            statusLabel.setText((isDeposit ? "Deposited " : "Withdrew ") + CURRENCY.format(amount) + ".");
            // IMPROVED: the balance display refreshes right after each deposit or withdrawal,
            // so the user doesn't have to click Show Balance to see the new amount.
            updateBalanceLabel();
            amountField.setText("");
        } catch (NumberFormatException e) {
            showError("Please enter a valid numeric amount.");
        } catch (IllegalArgumentException e) {
            showError(e.getMessage());
        }
        amountField.requestFocusInWindow();
    }

    // IMPROVED: one shared method updates the balance label. It's used by the Show Balance
    // button and after every successful deposit or withdrawal.
    /** Shows the current account balance in the balance panel. */
    private void updateBalanceLabel() {
        balanceLabel.setText("Current Balance: " + CURRENCY.format(account.getBalance()));
    }

    /** Displays the remaining balance, then closes the program. */
    private void exitApplication() {
        String remaining = CURRENCY.format(account.getBalance());
        System.out.println("Remaining balance at exit: " + remaining);
        JOptionPane.showMessageDialog(this,
                "Your remaining balance is " + remaining + ".\nThank you for banking with us!",
                TITLE, JOptionPane.INFORMATION_MESSAGE);
        dispose();
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Invalid Entry", JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Prompts until a valid starting balance is entered.
     *
     * @return the new account, or null if the user cancels
     */
    private static BankAccount promptForStartingBalance() {
        while (true) {
            String input = JOptionPane.showInputDialog(null,
                    "Enter your starting account balance:", TITLE, JOptionPane.QUESTION_MESSAGE);
            if (input == null) {
                return null;
            }
            try {
                return new BankAccount(Double.parseDouble(input.trim()));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Please enter a valid numeric balance.",
                        "Invalid Entry", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(null, e.getMessage(),
                        "Invalid Entry", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BankAccount account = promptForStartingBalance();
            if (account != null) {
                new BankBalanceGUI(account).setVisible(true);
            }
        });
    }
}
