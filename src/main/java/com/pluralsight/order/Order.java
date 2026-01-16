package com.pluralsight.order;

import com.pluralsight.core.Orderable;
import com.pluralsight.products.Sandwich;
import com.pluralsight.inventory.Drink;
import com.pluralsight.inventory.Side;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer's complete order.
 * Contains sandwiches, sides, and drinks with total calculation.
 */
public class Order {

    private List<OrderItem> items;

    public Order() {
        items = new ArrayList<>();
    }

    /**
     * Adds a sandwich to the order.
     */
    public void addSandwich(Sandwich sandwich) {
        items.add(new OrderItem(sandwich));
    }

    /**
     * Adds a side to the order.
     */
    public void addSide(Side side) {
        items.add(new OrderItem(side));
    }

    /**
     * Adds a drink to the order.
     */
    public void addDrink(Drink drink) {
        items.add(new OrderItem(drink));
    }

    /**
     * Adds any orderable item to the order.
     */
    public void addItem(Orderable item) {
        items.add(new OrderItem(item));
    }

    /**
     * Gets all items in the order.
     */
    public List<OrderItem> getItems() {
        return new ArrayList<>(items);
    }

    /**
     * Gets only sandwich items.
     */
    public List<Sandwich> getSandwiches() {
        List<Sandwich> sandwiches = new ArrayList<>();
        for (OrderItem item : items) {
            if (item.getItem() instanceof Sandwich) {
                sandwiches.add((Sandwich) item.getItem());
            }
        }
        return sandwiches;
    }

    /**
     * Checks if the order is empty.
     */
    public boolean isEmpty() {
        return items.isEmpty();
    }

    /**
     * Gets the total number of items.
     */
    public int getItemCount() {
        int count = 0;
        for (OrderItem item : items) {
            count += item.getQuantity();
        }
        return count;
    }

    /**
     * Calculates the total price of the order.
     */
    public double getTotal() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getTotalPrice();
        }
        return total;
    }

    /**
     * Clears all items from the order.
     */
    public void clear() {
        items.clear();
    }

    /**
     * Gets a formatted string representation of the order.
     */
    @Override
    public String toString() {
        if (items.isEmpty()) {
            return "Your order is empty.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Current Order:\n");
        sb.append("─".repeat(40)).append("\n");

        int index = 1;
        for (OrderItem item : items) {
            sb.append(String.format("%d) %s\n", index++, item.toString()));
        }

        sb.append("─".repeat(40)).append("\n");
        sb.append(String.format("TOTAL: $%.2f", getTotal()));

        return sb.toString();
    }

    /**
     * Gets a detailed receipt format string.
     */
    public String toReceiptString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Order Details:\n");
        sb.append("═".repeat(40)).append("\n\n");

        int sandwichNum = 1;
        for (OrderItem orderItem : items) {
            Orderable item = orderItem.getItem();
            if (item instanceof Sandwich) {
                Sandwich s = (Sandwich) item;
                sb.append(String.format("Sandwich #%d: %s\n", sandwichNum++, s.getName()));
                sb.append(s.getDetailedDescription());
                sb.append(String.format("Price: $%.2f\n", s.getPrice()));
                sb.append("─".repeat(40)).append("\n\n");
            } else {
                sb.append(orderItem.toString()).append("\n");
            }
        }

        sb.append("═".repeat(40)).append("\n");
        sb.append(String.format("TOTAL: $%.2f\n", getTotal()));

        return sb.toString();
    }
}

