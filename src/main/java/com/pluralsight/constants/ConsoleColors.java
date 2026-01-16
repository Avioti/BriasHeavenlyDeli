package com.pluralsight.constants;

/**
 * ANSI color codes for console output styling.
 * Provides colors for headers (green), bullet points (pink), and text (white).
 */
public final class ConsoleColors {

    // Prevent instantiation
    private ConsoleColors() {}

    // Reset
    public static final String RESET = "\u001B[0m";

    // Regular Colors
    public static final String BLACK = "\u001B[30m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String MAGENTA = "\u001B[35m"; // Pink
    public static final String CYAN = "\u001B[36m";
    public static final String WHITE = "\u001B[37m";

    // Bright/Bold Colors
    public static final String BRIGHT_GREEN = "\u001B[92m";
    public static final String BRIGHT_MAGENTA = "\u001B[95m"; // Bright Pink
    public static final String BRIGHT_WHITE = "\u001B[97m";
    public static final String BRIGHT_YELLOW = "\u001B[93m";

    // Styles
    public static final String BOLD = "\u001B[1m";
    public static final String UNDERLINE = "\u001B[4m";

    // Convenience Methods
    public static String green(String text) {
        return GREEN + text + RESET;
    }

    public static String pink(String text) {
        return MAGENTA + text + RESET;
    }

    public static String white(String text) {
        return WHITE + text + RESET;
    }

    public static String error(String text) {
        return RED + text + RESET;
    }

    public static String success(String text) {
        return GREEN + "✓ " + text + RESET;
    }

    public static String warning(String text) {
        return YELLOW + "⚠ " + text + RESET;
    }

    public static String price(double amount) {
        return YELLOW + String.format("$%.2f", amount) + RESET;
    }

    public static String header(String text) {
        return BOLD + GREEN + text + RESET;
    }

    public static String menuOption(int number, String description) {
        return MAGENTA + "  " + number + ") " + WHITE + description + RESET;
    }

    public static String bullet(String text) {
        return MAGENTA + "  • " + WHITE + text + RESET;
    }
}
