package com.pluralsight.ui;

import com.pluralsight.constants.ConsoleColors;
import com.pluralsight.utility.InputHandler;
import com.pluralsight.utility.ReceiptManager;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

/**
 * Screen for viewing past receipts.
 */
public class ReceiptScreen extends Screen {

    private InputHandler inputHandler;

    public ReceiptScreen(InputHandler inputHandler) {
        this.inputHandler = inputHandler;
    }

    @Override
    public void display() {
        printHeader("📜 RECEIPT HISTORY");
        printSpacing(1);

        List<File> receipts = ReceiptManager.getReceiptFiles();

        if (receipts.isEmpty()) {
            printWarning("No receipts found.");
            System.out.println(ConsoleColors.WHITE +
                "Complete an order to generate a receipt." + ConsoleColors.RESET);
            return;
        }

        // Display receipt list
        System.out.println(ConsoleColors.WHITE + "Available receipts:" + ConsoleColors.RESET);
        printSpacing(1);

        for (int i = 0; i < receipts.size(); i++) {
            File receipt = receipts.get(i);
            printMenuOption(i + 1, formatReceiptName(receipt.getName()));
        }
        printMenuOption(0, "Back to menu");

        printSpacing(1);
        int choice = inputHandler.readInt("Select receipt to view (0 to go back): ");

        if (choice == 0) {
            return;
        }

        if (choice < 1 || choice > receipts.size()) {
            printError("Invalid selection.");
            return;
        }

        // Display selected receipt
        File selectedReceipt = receipts.get(choice - 1);
        displayReceipt(selectedReceipt);
    }

    private void displayReceipt(File receiptFile) {
        printSpacing(1);
        printHeader("RECEIPT: " + receiptFile.getName());
        printSpacing(1);

        try {
            String content = Files.readString(receiptFile.toPath());
            System.out.println(ConsoleColors.WHITE + content + ConsoleColors.RESET);
        } catch (IOException e) {
            printError("Error reading receipt: " + e.getMessage());
        }

        printSeparator();
        inputHandler.waitForEnter();
    }

    private String formatReceiptName(String filename) {
        // Convert 20251114-095353.txt to 2025-11-14 09:53:53
        if (filename.length() >= 15) {
            String date = filename.substring(0, 4) + "-" +
                         filename.substring(4, 6) + "-" +
                         filename.substring(6, 8);
            String time = filename.substring(9, 11) + ":" +
                         filename.substring(11, 13) + ":" +
                         filename.substring(13, 15);
            return date + " " + time;
        }
        return filename;
    }
}

