package ch.zhaw.it.pm2.financealgorithm.utils.text;

import ch.zhaw.it.pm2.financealgorithm.dto.*;

import java.text.DecimalFormat;

/**
 * Utility class providing text formatting functions specifically for financial data display.
 * It includes methods to format stock information, numeric values to percentages, and numbers to a specific decimal format or as large readable numbers with separators.
 */
public class TextUtil {

    /**
     * A DecimalFormat object configured to format numbers as percentages with two decimal places.
     */
    private final static DecimalFormat PERCENTAGE_FORMAT = new DecimalFormat("0.00%");

    /**
     * A DecimalFormat object configured to format numbers with up to two decimal places.
     */
    private final static DecimalFormat DECIMAL_FORMAT = new DecimalFormat("##.00");

    /**
     * Constructs a formatted string that represents a comprehensive company title based on stock symbol information.
     * The title includes the stock's name, exchange short name, symbol, and currency.
     *
     * @param stockSymbol The StockSymbol object containing stock data.
     * @return A string formatted as "Name | Exchange | Symbol | Currency".
     */
    public static String getCompanyTitle(StockSymbol stockSymbol) {
        return stockSymbol.name() + " | " + stockSymbol.exchangeShortName() + " | " + stockSymbol.symbol() + " | " + stockSymbol.currency();
    }

    /**
     * Formats a double value as a percentage string with two decimal points accuracy.
     *
     * @param value The double value to be formatted.
     * @return A string representing the formatted percentage.
     */
    public static String formatToPercentage(double value) {
        return PERCENTAGE_FORMAT.format(value);
    }

    /**
     * Formats a double value as a percentage string with two decimal points accuracy.
     *
     * @param value The double value to be formatted.
     * @return A string representing the formatted percentage.
     */
    public static String roundToDecimalPlaces(double value) {
        return DECIMAL_FORMAT.format(value);
    }

    /**
     * Formats a large number to include apostrophes as thousand separators to enhance readability.
     * This method is particularly useful for formatting large numbers such as population sizes or monetary values.
     *
     * @param number The large number to be formatted.
     * @return A string representation of the number with thousand separators.
     */
    public static String formatLargeNumber(double number) {
        String formattedNumber = String.format("%.0f", number);
        StringBuilder sb = new StringBuilder(formattedNumber);
        int length = sb.length();
        for (int i = length - 3; i > 0; i -= 3) {
            sb.insert(i, "'");
        }
        return sb.toString();
    }
}
