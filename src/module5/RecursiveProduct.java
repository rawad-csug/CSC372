package module5;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

/**
 * Asks the user for five numbers and finds their product using recursion.
 * Both reading the numbers and multiplying them are done with recursive
 * methods instead of loops.
 */
public class RecursiveProduct {

    private static final int COUNT = 5;

    /**
     * Recursive product.
     * Base case: when index reaches the end of the array, return 1
     * (multiplying by 1 changes nothing).
     * Recursive case: multiply the current number by the product of the rest.
     */
    public static double product(double[] numbers, int index) {
        if (index == numbers.length) {
            return 1;
        }
        return numbers[index] * product(numbers, index + 1);
    }

    /**
     * Recursive input.
     * Base case: all five numbers have been read.
     * Recursive case: read one valid number, then call itself for the next slot.
     */
    public static void readNumbers(Scanner input, double[] numbers, int index) {
        if (index == numbers.length) {
            return;
        }
        numbers[index] = readOneNumber(input, index + 1);
        readNumbers(input, numbers, index + 1);
    }

    /** Keeps asking until the user types a valid number. */
    private static double readOneNumber(Scanner input, int position) {
        while (true) {
            System.out.print("Enter number " + position + " of " + COUNT + ": ");
            String entry = input.nextLine().trim();
            try {
                double value = Double.parseDouble(entry);
                if (Double.isFinite(value)) {
                    return value;
                }
            } catch (NumberFormatException e) {
                // handled below
            }
            System.out.println("  \"" + entry + "\" is not a valid number. Please try again.");
        }
    }

    /** Keeps asking until the user answers y/yes or n/no. Returns true for yes. */
    private static boolean askToContinue(Scanner input) {
        while (true) {
            System.out.print("\nCalculate another product? (y/n): ");
            String answer = input.nextLine().trim().toLowerCase();
            if (answer.equals("y") || answer.equals("yes")) {
                return true;
            }
            if (answer.equals("n") || answer.equals("no")) {
                return false;
            }
            System.out.println("  Please enter y or n.");
        }
    }

    /** Shows whole numbers without ".0" and trims extra decimal places. */
    private static String format(double value) {
        return new BigDecimal(value).setScale(6, RoundingMode.HALF_UP)
                .stripTrailingZeros().toPlainString();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("=== Recursive Product of Five Numbers ===");

        boolean again;
        do {
            double[] numbers = new double[COUNT];
            readNumbers(input, numbers, 0);

            StringBuilder expression = new StringBuilder();
            for (int i = 0; i < COUNT; i++) {
                expression.append(i == 0 ? "" : " x ").append(format(numbers[i]));
            }
            System.out.println("Product: " + expression + " = " + format(product(numbers, 0)));

            again = askToContinue(input);
            System.out.println();
        } while (again);

        System.out.println("Thank you for using the Recursive Product program. Goodbye!");
        input.close();
    }
}
