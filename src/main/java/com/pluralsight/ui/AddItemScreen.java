package com.pluralsight.ui;

import com.pluralsight.constants.ConsoleColors;
import com.pluralsight.constants.Size;
import com.pluralsight.inventory.Drink;
import com.pluralsight.inventory.Side;
import com.pluralsight.inventory.Side.SideType;
import com.pluralsight.order.Order;
import com.pluralsight.utility.InputHandler;

/**
 * Screen for adding sides and drinks to the order.
 */
public class AddItemScreen extends Screen {

    private InputHandler inputHandler;
    private Order currentOrder;

    public AddItemScreen(InputHandler inputHandler, Order currentOrder) {
        this.inputHandler = inputHandler;
        this.currentOrder = currentOrder;
    }

    @Override
    public void display() {
        offerSide();
        offerDrink();
    }

    private void offerSide() {
        printSubHeader("Add a Side?");

        SideType[] types = SideType.values();
        for (int i = 0; i < types.length; i++) {
            String priceStr = String.format(" - $%.2f", types[i].getPrice());
            printMenuOption(i + 1, types[i].getDisplayName() + priceStr);
        }
        printMenuOption(0, "No thanks");

        int choice = inputHandler.readInt("Select (0-" + types.length + "): ");

        if (choice > 0 && choice <= types.length) {
            SideType selected = SideType.fromIndex(choice);
            if (selected != null) {
                currentOrder.addSide(new Side(selected));
                printSuccess(selected.getDisplayName() + " added!");
            }
        }
    }

    private void offerDrink() {
        printSubHeader("Add a Drink?");

        printMenuOption(1, "Small  - $2.00");
        printMenuOption(2, "Medium - $2.50");
        printMenuOption(3, "Large  - $3.00");
        printMenuOption(0, "No thanks");

        int sizeChoice = inputHandler.readInt("Select size (0-3): ");

        if (sizeChoice == 0) {
            return;
        }

        Size drinkSize;
        switch (sizeChoice) {
            case 1:
                drinkSize = Size.SMALL;
                break;
            case 2:
                drinkSize = Size.MEDIUM;
                break;
            case 3:
                drinkSize = Size.LARGE;
                break;
            default:
                return;
        }

        // Select flavor
        printSubHeader("Select Flavor");
        String[] flavors = Drink.FLAVORS;
        for (int i = 0; i < flavors.length; i++) {
            printMenuOption(i + 1, flavors[i]);
        }

        int flavorChoice = inputHandler.readInt("Select flavor (1-" + flavors.length + "): ");

        if (flavorChoice < 1 || flavorChoice > flavors.length) {
            flavorChoice = 1; // Default to first flavor
        }

        String selectedFlavor = flavors[flavorChoice - 1];
        Drink drink = new Drink(drinkSize, selectedFlavor);
        currentOrder.addDrink(drink);
        printSuccess(drink.getDisplayString() + " added!");
    }
}

