package Module3;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

/**
 * CSC372 Module 3 - Creating a User Interface
 * A Swing window with a top menu bar holding four options:
 *   1. Print the current date and time in the text box
 *   2. Write the text box contents to log.txt
 *   3. Change the frame background to a random hue of green
 *   4. Exit the program
 */
public class MenuInterface extends JFrame implements ActionListener {

    private static final String LOG_FILE = "log.txt";
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm:ss a");

    // The green hue is picked once per execution and reused every time option 3 is selected
    private final Color greenHue = randomGreenHue();
    private final String greenHex = toHex(greenHue);

    private final JTextArea textBox = new JTextArea(6, 40);
    private final JPanel contentPanel = new JPanel(new BorderLayout(0, 10));
    private final JLabel statusLabel = new JLabel("Ready.");

    private final JMenuItem dateTimeItem = new JMenuItem("Print Date and Time");
    private final JMenuItem saveLogItem = new JMenuItem("Write Text Box to log.txt");
    private final JMenuItem greenItem = new JMenuItem("Change Background to Green (" + greenHex + ")");
    private final JMenuItem exitItem = new JMenuItem("Exit");

    public MenuInterface() {
        super("CSC372 Module 3 - Menu Interface");
        buildMenu();
        buildLayout();
    }

    // Routes each menu selection to its handler
    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        if (source == dateTimeItem) {
            printDateTime();
        } else if (source == saveLogItem) {
            writeLog();
        } else if (source == greenItem) {
            applyGreenBackground();
        } else if (source == exitItem) {
            exitProgram();
        }
    }

    // Option 1: append the current date and time to the text box
    private void printDateTime() {
        String stamp = LocalDateTime.now().format(FORMATTER);
        if (!textBox.getText().isEmpty()) {
            textBox.append("\n");
        }
        textBox.append(stamp);
        statusLabel.setText("Date and time printed: " + stamp);
    }

    // Option 2: write the full text box contents to log.txt (overwrites the previous file)
    private void writeLog() {
        String contents = textBox.getText();
        if (contents.trim().isEmpty()) {
            statusLabel.setText("Text box is empty - nothing was written to " + LOG_FILE + ".");
            return;
        }

        File logFile = new File(LOG_FILE);
        try (FileWriter writer = new FileWriter(logFile)) {
            writer.write(contents);
            int lineCount = textBox.getLineCount();
            statusLabel.setText("Wrote " + lineCount + " line(s) to " + logFile.getAbsolutePath());
        } catch (IOException ex) {
            statusLabel.setText("Could not write to " + LOG_FILE + ".");
            JOptionPane.showMessageDialog(this,
                    "Error writing to " + LOG_FILE + ": " + ex.getMessage(),
                    "File Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Option 3: apply this run's random green hue to the frame background
    private void applyGreenBackground() {
        contentPanel.setBackground(greenHue);
        statusLabel.setText("Background changed to green hue " + greenHex);
    }

    // Option 4: confirm and close the program
    private void exitProgram() {
        JOptionPane.showMessageDialog(this, "Exiting the program. Goodbye!",
                "Exit", JOptionPane.INFORMATION_MESSAGE);
        dispose();
        System.exit(0);
    }

    // Picks a random color whose hue falls in the green band of the color wheel (90-150 degrees)
    private static Color randomGreenHue() {
        Random random = new Random();
        float hue = (90f + random.nextFloat() * 60f) / 360f;
        float saturation = 0.5f + random.nextFloat() * 0.5f;
        float brightness = 0.5f + random.nextFloat() * 0.5f;
        return Color.getHSBColor(hue, saturation, brightness);
    }

    private static String toHex(Color color) {
        return String.format("#%02X%02X%02X", color.getRed(), color.getGreen(), color.getBlue());
    }

    // Places all four menu items directly on the top bar, side by side
    private void buildMenu() {
        JMenuBar menuBar = new JMenuBar();
        JMenuItem[] items = {dateTimeItem, saveLogItem, greenItem, exitItem};
        for (JMenuItem item : items) {
            item.addActionListener(this);
            item.setFont(item.getFont().deriveFont(Font.BOLD, 14f));
            item.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));

            // Size each item to its own label so nothing is clipped or stretched
            FontMetrics metrics = item.getFontMetrics(item.getFont());
            Dimension size = new Dimension(metrics.stringWidth(item.getText()) + 32,
                    metrics.getHeight() + 20);
            item.setPreferredSize(size);
            item.setMaximumSize(size);

            // Highlight an item while the mouse is over it
            item.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    item.getModel().setArmed(true);
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    item.getModel().setArmed(false);
                }
            });
            menuBar.add(item);
        }
        setJMenuBar(menuBar);
    }

    private void buildLayout() {
        textBox.setLineWrap(true);
        textBox.setWrapStyleWord(true);

        // Padding around the text box leaves the frame background visible when it turns green
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        contentPanel.add(new JScrollPane(textBox), BorderLayout.CENTER);
        contentPanel.add(statusLabel, BorderLayout.SOUTH);
        setContentPane(contentPanel);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MenuInterface().setVisible(true));
    }
}