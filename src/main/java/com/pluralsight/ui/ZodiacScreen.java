package com.pluralsight.ui;

import com.pluralsight.constants.ConsoleColors;
import com.pluralsight.inventory.InventoryHandler;
import com.pluralsight.order.Order;
import com.pluralsight.products.ZodiacSandwich;
import com.pluralsight.utility.InputHandler;

/**
 * Screen for ordering zodiac-themed sandwiches.
 */
public class ZodiacScreen extends Screen {

    private InputHandler inputHandler;
    private InventoryHandler inventory;
    private Order currentOrder;

    public ZodiacScreen(InputHandler inputHandler, InventoryHandler inventory, Order currentOrder) {
        this.inputHandler = inputHandler;
        this.inventory = inventory;
        this.currentOrder = currentOrder;
    }

    @Override
    public void display() {
        printHeader("✨ ZODIAC SANDWICH MENU ✨");
        printSpacing(1);

        System.out.println(ConsoleColors.WHITE +
            "Choose your zodiac sign for a specially crafted sandwich!" + ConsoleColors.RESET);
        printSpacing(1);

        // Display all zodiac options
        String[] signs = ZodiacSandwich.getAllSigns();
        for (int i = 0; i < signs.length; i++) {
            ZodiacSandwich preview = new ZodiacSandwich(signs[i]);
            String priceStr = String.format(" - $%.2f", preview.getPrice());
            printMenuOption(i + 1, preview.getName() + priceStr);
        }
        printMenuOption(0, "Cancel");

        printSpacing(1);
        int choice = inputHandler.readInt("Select zodiac sign (1-12) or 0 to cancel: ");

        if (choice == 0) {
            printWarning("Order cancelled.");
            return;
        }

        if (choice < 1 || choice > 12) {
            printError("Invalid selection.");
            return;
        }

        // Create the selected zodiac sandwich
        String selectedSign = signs[choice - 1];
        ZodiacSandwich sandwich = new ZodiacSandwich(selectedSign);

        // Show sandwich details
        showSandwichDetails(sandwich);

        // Confirm order
        String confirm = inputHandler.readString("Add to order? (yes/no): ");
        if (confirm.equalsIgnoreCase("yes") || confirm.equalsIgnoreCase("y")) {
            currentOrder.addSandwich(sandwich);
            printSuccess(sandwich.getName() + " added to order!");

            // Offer sides and drinks
            AddItemScreen addItemScreen = new AddItemScreen(inputHandler, currentOrder);
            addItemScreen.display();

            // Checkout option
            offerCheckout();
        } else {
            printWarning("Order cancelled.");
        }
    }

    private void showSandwichDetails(ZodiacSandwich sandwich) {
        printSpacing(1);
        printHeader("✨ " + sandwich.getZodiacSign().toUpperCase() + " ✨");

        System.out.println(ConsoleColors.WHITE + sandwich.getName() + ConsoleColors.RESET);
        printSpacing(1);
        System.out.println(ConsoleColors.WHITE + sandwich.getDetailedDescription() + ConsoleColors.RESET);
        printPrice("Price", sandwich.getPrice());
        printSeparator();
    }

    private void offerCheckout() {
        printSpacing(1);
        System.out.println(ConsoleColors.WHITE + "What would you like to do?" + ConsoleColors.RESET);
        printMenuOption(1, "Order another zodiac sandwich");
        printMenuOption(2, "Build a custom sandwich");
        printMenuOption(3, "Checkout");
        printMenuOption(0, "Return to main menu");

        int choice = inputHandler.readInt("Select: ");

        switch (choice) {
            case 1:
                display();
                break;
            case 2:
                SandwichScreen sandwichScreen = new SandwichScreen(inputHandler, inventory, currentOrder);
                sandwichScreen.display();
                break;
            case 3:
                CheckoutScreen checkoutScreen = new CheckoutScreen(inputHandler, currentOrder);
                checkoutScreen.display();
                break;
            default:
                // Return to main menu
                break;
        }
    }
}

