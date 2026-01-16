package com.pluralsight.ui;

import com.pluralsight.constants.ConsoleColors;
import com.pluralsight.order.Order;
import com.pluralsight.utility.InputHandler;
import com.pluralsight.utility.ReceiptManager;

import java.io.IOException;

/**
 * Screen for checkout and receipt generation.
 */
public class CheckoutScreen extends Screen {

    private InputHandler inputHandler;
    private Order currentOrder;

    public CheckoutScreen(InputHandler inputHandler, Order currentOrder) {
        this.inputHandler = inputHandler;
        this.currentOrder = currentOrder;
    }

    @Override
    public void display() {
        if (currentOrder.isEmpty()) {
            printWarning("Your order is empty!");
            return;
        }

        printHeader("📋 CHECKOUT");
        printSpacing(1);

        // Display order summary
        System.out.println(ConsoleColors.WHITE +
            currentOrder.toReceiptString() + ConsoleColors.RESET);

        printSpacing(1);
        printMenuOption(1, "Confirm & Pay");
        printMenuOption(2, "Continue Shopping");
        printMenuOption(0, "Cancel Order");

        int choice = inputHandler.readInt("Select: ");

        switch (choice) {
            case 1:
                processCheckout();
                break;
            case 2:
                printSuccess("Returning to menu...");
                break;
            case 0:
                cancelOrder();
                break;
            default:
                printError("Invalid option.");
        }
    }

    private void processCheckout() {
        String confirm = inputHandler.readString("Confirm payment? (yes/no): ");

        if (!confirm.equalsIgnoreCase("yes") && !confirm.equalsIgnoreCase("y")) {
            printWarning("Checkout cancelled.");
            return;
        }

        try {
            String receiptPath = ReceiptManager.writeReceipt(currentOrder);

            printSpacing(1);
            printHeader("✅ ORDER COMPLETE!");
            printSpacing(1);

            printSuccess("Payment processed successfully!");
            System.out.println(ConsoleColors.WHITE +
                "Receipt saved to: " + receiptPath + ConsoleColors.RESET);

            printSpacing(1);
            System.out.println(ConsoleColors.MAGENTA +
                "  Thank you for ordering from Bria's Heavenly Deli!" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.MAGENTA +
                "  Enjoy your meal! 🥪" + ConsoleColors.RESET);

            // Clear the order for next customer
            currentOrder.clear();

        } catch (IOException e) {
            printError("Error saving receipt: " + e.getMessage());
        }
    }

    private void cancelOrder() {
        String confirm = inputHandler.readString("Are you sure you want to cancel? (yes/no): ");

        if (confirm.equalsIgnoreCase("yes") || confirm.equalsIgnoreCase("y")) {
            currentOrder.clear();
            printSuccess("Order cancelled.");
        } else {
            printSuccess("Order kept.");
        }
    }
}

