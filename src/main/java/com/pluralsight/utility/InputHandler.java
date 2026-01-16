package com.pluralsight.utility;

import java.util.Scanner;

/**
 * Handles all user input operations.
 * Provides type-safe input reading with validation.
 */
public class InputHandler {

    private Scanner scanner;

    public InputHandler() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Reads a string input from the user.
     */
    public String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    /**
     * Reads a string without a prompt.
     */
    public String readString() {
        return scanner.nextLine().trim();
    }

    /**
     * Reads an integer from user input.
     * Returns 0 if input is invalid.
     */
    public int readInt(String prompt) {
        System.out.print(prompt);
        String line = scanner.nextLine().trim();

        if (line.isEmpty()) {
            return 0;
        }

        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    /**
     * Reads an integer without a prompt.
     */
    public int readInt() {
        String line = scanner.nextLine().trim();

        if (line.isEmpty()) {
            return 0;
        }

        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    /**
     * Reads multiple integers separated by commas.
     * Example: "1,3,5" returns [1, 3, 5]
     */
    public int[] readMultipleInts() {
        String line = scanner.nextLine().trim();

        if (line.isEmpty() || line.equals("0")) {
            return new int[0];
        }

        String[] parts = line.split(",");
        int[] result = new int[parts.length];

        for (int i = 0; i < parts.length; i++) {
            try {
                result[i] = Integer.parseInt(parts[i].trim());
            } catch (NumberFormatException e) {
                result[i] = 0;
            }
        }

        return result;
    }

    /**
     * Reads a double from user input.
     * Returns 0.0 if input is invalid.
     */
    public double readDouble(String prompt) {
        System.out.print(prompt);
        String line = scanner.nextLine().trim();

        if (line.isEmpty()) {
            return 0.0;
        }

        try {
            return Double.parseDouble(line);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    /**
     * Reads a boolean yes/no response.
     */
    public boolean readYesNo(String prompt) {
        System.out.print(prompt);
        String line = scanner.nextLine().trim().toLowerCase();
        return line.equals("yes") || line.equals("y");
    }

    /**
     * Waits for the user to press Enter.
     */
    public void waitForEnter() {
        System.out.print("Press ENTER to continue...");
        scanner.nextLine();
    }

    /**
     * Waits for the user to press Enter without printing a prompt.
     */
    public void waitForEnterSilent() {
        scanner.nextLine();
    }

    /**
     * Closes the scanner.
     */
    public void close() {
        if (scanner != null) {
            scanner.close();
        }
    }
}
