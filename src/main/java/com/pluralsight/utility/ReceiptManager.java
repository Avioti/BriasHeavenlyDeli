package com.pluralsight.utility;

import com.pluralsight.order.Order;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Handles receipt generation and management.
 * Saves receipts to files and provides receipt retrieval.
 */
public class ReceiptManager {

    private static final String RECEIPTS_FOLDER = "receipts";
    private static final DateTimeFormatter FILE_NAME_FORMAT =
        DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
    private static final DateTimeFormatter DISPLAY_DATE_FORMAT =
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Writes an order receipt to a file.
     * Returns the path to the created file.
     */
    public static String writeReceipt(Order order) throws IOException {
        if (order == null || order.isEmpty()) {
            throw new IllegalArgumentException("Cannot write an empty order to receipt.");
        }

        // Ensure receipts directory exists
        File folder = new File(RECEIPTS_FOLDER);
        if (!folder.exists()) {
            folder.mkdir();
        }

        // Build filename with timestamp
        LocalDateTime now = LocalDateTime.now();
        String timestamp = now.format(FILE_NAME_FORMAT);
        String filename = timestamp + ".txt";
        File out = new File(folder, filename);

        // Write the order to file
        try (FileWriter writer = new FileWriter(out)) {
            writer.write(buildReceiptContent(order, now));
        }

        return out.getAbsolutePath();
    }

    /**
     * Builds the receipt content string.
     */
    private static String buildReceiptContent(Order order, LocalDateTime dateTime) {
        StringBuilder sb = new StringBuilder();

        sb.append("═".repeat(45)).append("\n");
        sb.append("     BRIA'S HEAVENLY DELI - RECEIPT\n");
        sb.append("═".repeat(45)).append("\n\n");

        sb.append("Date: ").append(dateTime.format(DISPLAY_DATE_FORMAT)).append("\n\n");

        sb.append(order.toReceiptString()).append("\n");

        sb.append("─".repeat(45)).append("\n");
        sb.append("     Thank you for ordering from\n");
        sb.append("       Bria's Heavenly Deli!\n");
        sb.append("        See you again soon!\n");
        sb.append("═".repeat(45)).append("\n");

        return sb.toString();
    }

    /**
     * Gets all receipt files sorted by date (newest first).
     */
    public static List<File> getReceiptFiles() {
        File folder = new File(RECEIPTS_FOLDER);

        if (!folder.exists() || !folder.isDirectory()) {
            return new ArrayList<>();
        }

        File[] files = folder.listFiles((dir, name) -> name.endsWith(".txt"));

        if (files == null || files.length == 0) {
            return new ArrayList<>();
        }

        // Sort by filename (which includes timestamp) in reverse order
        Arrays.sort(files, Comparator.comparing(File::getName).reversed());

        return Arrays.asList(files);
    }

    /**
     * Gets the receipts folder path.
     */
    public static String getReceiptsFolder() {
        return RECEIPTS_FOLDER;
    }
}

