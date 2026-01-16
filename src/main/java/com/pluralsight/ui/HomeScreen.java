package com.pluralsight.ui;

import com.pluralsight.constants.ConsoleColors;
import com.pluralsight.constants.MenuOptions;
import com.pluralsight.inventory.InventoryHandler;
import com.pluralsight.order.Order;
import com.pluralsight.utility.InputHandler;

/**
 * Main home screen with the consolidated menu options.
 */
public class HomeScreen extends Screen {

    private InputHandler inputHandler;
    private Order currentOrder;
    private InventoryHandler inventory;

    public HomeScreen(InputHandler inputHandler) {
        this.inputHandler = inputHandler;
        this.currentOrder = new Order();
        this.inventory = new InventoryHandler();
    }

    private static final int MENU_CHECKOUT = 5;

    @Override
    public void display() {
        boolean running = true;

        while (running) {
            printMainMenu();
            int choice = inputHandler.readInt("Select option: ");

            switch (choice) {
                case MenuOptions.MAIN_ORDER_SANDWICH:
                    orderCustomSandwich();
                    break;

                case MenuOptions.MAIN_ORDER_ZODIAC:
                    orderZodiacSandwich();
                    break;

                case MenuOptions.MAIN_VIEW_RECEIPTS:
                    viewReceipts();
                    break;

                case MenuOptions.MAIN_EXIT:
                    running = confirmExit();
                    break;

                case MENU_CHECKOUT:
                    if (!currentOrder.isEmpty()) {
                        checkout();
                    } else {
                        printError("Invalid option. Please choose 1-4.");
                    }
                    break;

                default:
                    if (!currentOrder.isEmpty()) {
                        printError("Invalid option. Please choose 1-5.");
                    } else {
                        printError("Invalid option. Please choose 1-4.");
                    }
            }
        }

        printGoodbye();
    }

    private void printMainMenu() {
        printSpacing(1);
        printHeader("BRIA'S HEAVENLY DELI");
        printSpacing(1);

        printMenuOption(MenuOptions.MAIN_ORDER_SANDWICH, "Order Sandwich Meal");
        printMenuOption(MenuOptions.MAIN_ORDER_ZODIAC, "Order Zodiac Sandwich");
        printMenuOption(MenuOptions.MAIN_VIEW_RECEIPTS, "View Receipts");
        printMenuOption(MenuOptions.MAIN_EXIT, "Exit");

        // Show checkout option if there are items in the cart
        if (!currentOrder.isEmpty()) {
            printSpacing(1);
            System.out.println(ConsoleColors.CYAN +
                "  Current Order: " + currentOrder.getItemCount() +
                " item(s) - " + ConsoleColors.price(currentOrder.getTotal()));
            printMenuOption(MENU_CHECKOUT, "Checkout");
        }

        printSpacing(1);
    }

    private void orderCustomSandwich() {
        SandwichScreen sandwichScreen = new SandwichScreen(inputHandler, inventory, currentOrder);
        sandwichScreen.display();
    }

    private void orderZodiacSandwich() {
        ZodiacScreen zodiacScreen = new ZodiacScreen(inputHandler, inventory, currentOrder);
        zodiacScreen.display();
    }

    private void viewReceipts() {
        ReceiptScreen receiptScreen = new ReceiptScreen(inputHandler);
        receiptScreen.display();
    }

    private void checkout() {
        CheckoutScreen checkoutScreen = new CheckoutScreen(inputHandler, currentOrder);
        checkoutScreen.display();
    }

    private boolean confirmExit() {
        if (!currentOrder.isEmpty()) {
            printWarning("You have items in your order!");
            System.out.println(currentOrder);

            String confirm = inputHandler.readString("Abandon order and exit? (yes/no): ");
            if (!confirm.equalsIgnoreCase("yes")) {
                return true; // Continue running
            }
        }
        return false; // Exit
    }

    private void printGoodbye() {
        printSpacing(1);
        printHeader("Thank You!");
        System.out.println(ConsoleColors.WHITE +
            centerText("Thank you for visiting Bria's Heavenly Deli!", DEFAULT_WIDTH));
        System.out.println(ConsoleColors.MAGENTA +
            centerText("See you soon! 🥪", DEFAULT_WIDTH) + ConsoleColors.RESET);
        printSpacing(1);
    }
}

