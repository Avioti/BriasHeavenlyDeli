package com.pluralsight.ui;

import com.pluralsight.constants.ConsoleColors;

/**
 * Base class for all screen classes.
 * Provides common UI functionality and formatting.
 */
public abstract class Screen {

    protected static final int DEFAULT_WIDTH = 45;
    protected static final String BORDER_DOUBLE = "═";
    protected static final String BORDER_SINGLE = "─";

    /**
     * Displays the screen content.
     */
    public abstract void display();

    /**
     * Prints a header with double border.
     */
    protected void printHeader(String title) {
        String border = BORDER_DOUBLE.repeat(DEFAULT_WIDTH);
        System.out.println(ConsoleColors.GREEN + border);
        System.out.println(centerText(title, DEFAULT_WIDTH));
        System.out.println(border + ConsoleColors.RESET);
    }

    /**
     * Prints a sub-header with single border.
     */
    protected void printSubHeader(String title) {
        String line = BORDER_SINGLE.repeat(DEFAULT_WIDTH);
        System.out.println();
        System.out.println(ConsoleColors.GREEN + title + ConsoleColors.RESET);
        System.out.println(ConsoleColors.GREEN + line + ConsoleColors.RESET);
    }

    /**
     * Prints a menu option.
     */
    protected void printMenuOption(int number, String description) {
        System.out.println(ConsoleColors.menuOption(number, description));
    }

    /**
     * Prints a bullet point.
     */
    protected void printBullet(String text) {
        System.out.println(ConsoleColors.bullet(text));
    }

    /**
     * Prints a success message.
     */
    protected void printSuccess(String message) {
        System.out.println(ConsoleColors.success(message));
    }

    /**
     * Prints an error message.
     */
    protected void printError(String message) {
        System.out.println(ConsoleColors.error("✗ " + message));
    }

    /**
     * Prints a warning message.
     */
    protected void printWarning(String message) {
        System.out.println(ConsoleColors.warning(message));
    }

    /**
     * Prints a price.
     */
    protected void printPrice(String label, double amount) {
        System.out.println(ConsoleColors.WHITE + label + ": " + ConsoleColors.price(amount));
    }

    /**
     * Prints a total with border.
     */
    protected void printTotal(double amount) {
        String line = BORDER_SINGLE.repeat(DEFAULT_WIDTH);
        System.out.println(ConsoleColors.GREEN + line + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BOLD + ConsoleColors.WHITE +
            "TOTAL: " + ConsoleColors.price(amount));
    }

    /**
     * Prints blank lines for spacing.
     */
    protected void printSpacing(int lines) {
        for (int i = 0; i < lines; i++) {
            System.out.println();
        }
    }

    /**
     * Centers text within a given width.
     */
    protected String centerText(String text, int width) {
        if (text.length() >= width) {
            return text;
        }
        int padding = (width - text.length()) / 2;
        return " ".repeat(padding) + text;
    }

    /**
     * Prints a separator line.
     */
    protected void printSeparator() {
        System.out.println(ConsoleColors.GREEN +
            BORDER_SINGLE.repeat(DEFAULT_WIDTH) + ConsoleColors.RESET);
    }
}
