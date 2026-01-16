package com.pluralsight.ui;

import com.pluralsight.constants.BreadType;
import com.pluralsight.constants.ConsoleColors;
import com.pluralsight.constants.Size;
import com.pluralsight.inventory.Ingredient;
import com.pluralsight.inventory.InventoryHandler;
import com.pluralsight.order.Order;
import com.pluralsight.products.Sandwich;
import com.pluralsight.products.SandwichBuilder;
import com.pluralsight.utility.InputHandler;

import java.util.List;

/**
 * Screen for building custom sandwiches.
 * Guides user through bread, size, and topping selection.
 */
public class SandwichScreen extends Screen {

    private InputHandler inputHandler;
    private InventoryHandler inventory;
    private Order currentOrder;
    private SandwichBuilder builder;

    public SandwichScreen(InputHandler inputHandler, InventoryHandler inventory, Order currentOrder) {
        this.inputHandler = inputHandler;
        this.inventory = inventory;
        this.currentOrder = currentOrder;
        this.builder = new SandwichBuilder(inventory);
    }

    @Override
    public void display() {
        printHeader("🥪 BUILD YOUR SANDWICH");

        // Step 1: Choose Bread
        BreadType bread = selectBread();
        builder.withBread(bread);

        // Step 2: Choose Size
        Size size = selectSize();
        builder.withSize(size);

        // Step 3: Choose Meats
        selectMeats();

        // Step 4: Choose Cheeses
        selectCheeses();

        // Step 5: Choose Toppings
        selectToppings();

        // Step 6: Choose Sauces
        selectSauces();

        // Step 7: Toasted?
        boolean toasted = selectToasted();
        builder.toasted(toasted);

        // Review and confirm
        Sandwich sandwich = builder.build();
        if (confirmSandwich(sandwich)) {
            currentOrder.addSandwich(sandwich);
            printSuccess("Sandwich added to order!");

            // Offer sides and drinks
            AddItemScreen addItemScreen = new AddItemScreen(inputHandler, currentOrder);
            addItemScreen.display();

            // Checkout option
            offerCheckout();
        } else {
            printWarning("Sandwich cancelled.");
        }
    }

    private BreadType selectBread() {
        printSubHeader("Step 1: Choose Your Bread");

        BreadType[] types = BreadType.values();
        for (int i = 0; i < types.length; i++) {
            printMenuOption(i + 1, types[i].getDisplayName());
        }

        int choice = inputHandler.readInt("Select bread (1-" + types.length + "): ");
        BreadType selected = BreadType.fromIndex(choice);
        printSuccess(selected.getDisplayName() + " bread selected!");
        return selected;
    }

    private Size selectSize() {
        printSubHeader("Step 2: Choose Your Size");

        Size[] sizes = Size.values();
        for (int i = 0; i < sizes.length; i++) {
            String priceStr = String.format(" - $%.2f", sizes[i].getBasePrice());
            printMenuOption(i + 1, sizes[i].toString() + priceStr);
        }

        int choice = inputHandler.readInt("Select size (1-" + sizes.length + "): ");
        Size selected = Size.fromIndex(choice);
        printSuccess(selected.toString() + " selected!");
        return selected;
    }

    private void selectMeats() {
        printSubHeader("Step 3: Choose Your Meats");

        List<Ingredient> meats = inventory.getMeats();
        displayIngredients(meats);

        System.out.println(ConsoleColors.WHITE +
            "Enter numbers separated by commas (or 0 for none):" + ConsoleColors.RESET);

        int[] selections = inputHandler.readMultipleInts();
        for (int index : selections) {
            if (index > 0) {
                builder.addMeatByIndex(index);
            }
        }

        printRunningTotal();
    }

    private void selectCheeses() {
        printSubHeader("Step 4: Choose Your Cheeses");

        List<Ingredient> cheeses = inventory.getCheeses();
        displayIngredients(cheeses);

        System.out.println(ConsoleColors.WHITE +
            "Enter numbers separated by commas (or 0 for none):" + ConsoleColors.RESET);

        int[] selections = inputHandler.readMultipleInts();
        for (int index : selections) {
            if (index > 0) {
                builder.addCheeseByIndex(index);
            }
        }

        printRunningTotal();
    }

    private void selectToppings() {
        printSubHeader("Step 5: Choose Your Toppings (FREE)");

        List<Ingredient> toppings = inventory.getToppings();
        displayIngredients(toppings);

        System.out.println(ConsoleColors.WHITE +
            "Enter numbers separated by commas (or 0 for none):" + ConsoleColors.RESET);

        int[] selections = inputHandler.readMultipleInts();
        for (int index : selections) {
            if (index > 0) {
                builder.addToppingByIndex(index);
            }
        }
    }

    private void selectSauces() {
        printSubHeader("Step 6: Choose Your Sauces");

        List<Ingredient> sauces = inventory.getSauces();
        displayIngredients(sauces);

        System.out.println(ConsoleColors.WHITE +
            "Enter numbers separated by commas (or 0 for none):" + ConsoleColors.RESET);

        int[] selections = inputHandler.readMultipleInts();
        for (int index : selections) {
            if (index > 0) {
                builder.addSauceByIndex(index);
            }
        }
    }

    private boolean selectToasted() {
        printSubHeader("Step 7: Toasted?");

        String answer = inputHandler.readString("Would you like it toasted? (yes/no): ");
        boolean toasted = answer.equalsIgnoreCase("yes") || answer.equalsIgnoreCase("y");

        if (toasted) {
            printSuccess("Toasted!");
        }

        return toasted;
    }

    private void displayIngredients(List<Ingredient> ingredients) {
        for (int i = 0; i < ingredients.size(); i++) {
            Ingredient ing = ingredients.get(i);
            String priceStr = ing.getPrice() > 0 ?
                String.format(" (+$%.2f)", ing.getPrice()) : "";
            printMenuOption(i + 1, ing.getName() + priceStr);
        }
        printMenuOption(0, "None / Done");
    }

    private void printRunningTotal() {
        System.out.println(ConsoleColors.CYAN +
            "Running total: " + ConsoleColors.price(builder.getCurrentPrice()));
    }

    private boolean confirmSandwich(Sandwich sandwich) {
        printSpacing(1);
        printHeader("🥪 YOUR SANDWICH");

        System.out.println(ConsoleColors.WHITE + sandwich.getDetailedDescription() + ConsoleColors.RESET);
        printPrice("Sandwich Total", sandwich.getPrice());

        printSeparator();

        String confirm = inputHandler.readString("Add to order? (yes/no): ");
        return confirm.equalsIgnoreCase("yes") || confirm.equalsIgnoreCase("y");
    }

    private void offerCheckout() {
        printSpacing(1);
        System.out.println(ConsoleColors.WHITE + "What would you like to do?" + ConsoleColors.RESET);
        printMenuOption(1, "Order another sandwich");
        printMenuOption(2, "Checkout");
        printMenuOption(0, "Return to main menu");

        int choice = inputHandler.readInt("Select: ");

        if (choice == 1) {
            // Reset builder and start again
            builder.reset();
            display();
        } else if (choice == 2) {
            CheckoutScreen checkoutScreen = new CheckoutScreen(inputHandler, currentOrder);
            checkoutScreen.display();
        }
        // Otherwise return to main menu
    }
}

