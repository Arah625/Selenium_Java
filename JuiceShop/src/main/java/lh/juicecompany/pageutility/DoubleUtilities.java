package lh.juicecompany.pageutility;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Random;

/**
 * A utility class for operations related to doubles. It includes methods for parsing strings to doubles with precision handling.
 * This class is designed to facilitate common numerical tasks that involve converting and manipulating floating-point values.
 */
public class DoubleUtilities {

    static Random random = new Random();

    private DoubleUtilities() {
        // Private constructor to prevent instantiation
    }

    /**
     * Parses a string into a double without any decimal precision adjustments.
     * <p>
     * This method attempts to convert the specified string into a double value. If the string cannot be converted into a
     * double, it throws an IllegalArgumentException.
     * <p>
     * Usage Example:
     * <pre>
     * {@code
     * String numberStr = "1024.55678";
     * try {
     *     double number = parseStringToDouble(numberStr);
     *     System.out.println("Parsed number: " + number);
     * } catch (IllegalArgumentException e) {
     *     System.err.println("Conversion error: " + e.getMessage());
     * }
     * }
     * </pre>
     *
     * @param valueInString The string to be converted into a double.
     * @return the double value of the string.
     * @throws IllegalArgumentException if the string cannot be converted into a double.
     */
    public static double parseStringToDouble(String valueInString) {
        try {
            return Double.parseDouble(valueInString);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid string for conversion to double: " + valueInString, e);
        }
    }

    /**
     * Parses a string into a double and sets its precision to a specified number of decimal places.
     * <p>
     * This method converts a string to a double and rounds it to the specified number of decimal places using the HALF_UP rounding mode.
     * <p>
     * Usage Example:
     * <pre>
     * {@code
     * String numberStr = "1024.55678";
     * try {
     *     double number = parseStringToDouble(numberStr, 2);
     *     System.out.println("Rounded number: " + number);
     * } catch (IllegalArgumentException e) {
     *     System.err.println("Conversion error: " + e.getMessage());
     * }
     * }
     * </pre>
     *
     * @param valueInString The string to be converted into a double.
     * @param decimalPlaces The number of decimal places to round the value to.
     * @return the double value rounded to the specified number of decimal places.
     * @throws IllegalArgumentException if the string cannot be converted into a double.
     */
    public static double parseStringToDouble(String valueInString, int decimalPlaces) {
        double number = parseStringToDouble(valueInString);
        return setDecimalPrecision(number, decimalPlaces);
    }

    /**
     * Sets the precision of a double to a specified number of decimal places.
     * <p>
     * This method rounds a given double value to the specified number of decimal places using the HALF_UP rounding mode.
     * It utilizes BigDecimal for precise decimal manipulation, ensuring that rounding behaves predictably and correctly.
     * <p>
     * Usage Example:
     * <pre>
     * {@code
     * double rawNumber = 1024.55678;
     * double roundedNumber = setDecimalPrecision(rawNumber, 2);
     * System.out.println("Rounded number: " + roundedNumber);
     * }
     * </pre>
     *
     * @param value         The double value to be rounded.
     * @param decimalPlaces The number of decimal places to round the value to.
     * @return the double value rounded to the specified number of decimal places.
     */
    public static double setDecimalPrecision(double value, int decimalPlaces) {
        BigDecimal decimal = BigDecimal.valueOf(value).setScale(decimalPlaces, RoundingMode.HALF_UP);
        return decimal.doubleValue();
    }

    /**
     * Computes the difference between two numeric values represented as strings and rounds the result to the specified number of decimal places.
     * <p>
     * This method uses BigDecimal for precise arithmetic operations to avoid errors associated with floating-point
     * calculations. It allows specifying the number of decimal places for rounding the result, which is crucial for applications
     * requiring specific precision, such as financial calculations.
     * <p>
     * Usage Example:
     * <pre>
     * {@code
     * String value1 = "0.00";
     * String value2 = "10.23456";
     * BigDecimal difference = calculateDifference(value1, value2, 2);
     * System.out.println("The difference is: " + difference);  // Outputs: 10.23
     * }
     * </pre>
     *
     * @param value1        The first numeric value as a string.
     * @param value2        The second numeric value as a string.
     * @param decimalPlaces The number of decimal places to round the result to.
     * @return A BigDecimal representing the difference between the two values, rounded to the specified number of decimal places.
     * @throws IllegalArgumentException if either string is not a valid representation of a numeric value or decimalPlaces is negative.
     */
    public static Double calculateDifference(String value1, String value2, int decimalPlaces) {
        if (decimalPlaces < 0) {
            throw new IllegalArgumentException("Decimal places must be non-negative.");
        }
        try {
            BigDecimal number1 = new BigDecimal(value1);
            BigDecimal number2 = new BigDecimal(value2);
            BigDecimal difference = number2.subtract(number1);
            return difference.setScale(decimalPlaces, RoundingMode.HALF_UP).doubleValue();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid input for conversion to BigDecimal: " + e.getMessage(), e);
        }
    }
}
