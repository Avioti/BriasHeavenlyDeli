package com.pluralsight.order;

import com.pluralsight.core.Orderable;

/**
 * Represents an individual item in an order.
 * Wraps any Orderable item with quantity tracking.
 */
public class OrderItem {

    private Orderable item;
    private int quantity;

    public OrderItem(Orderable item) {
        this.item = item;
        this.quantity = 1;
    }

    public OrderItem(Orderable item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    public Orderable getItem() {
        return item;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void incrementQuantity() {
        this.quantity++;
    }

    /**
     * Gets the total price for this item (price × quantity).
     */
    public double getTotalPrice() {
        return item.getPrice() * quantity;
    }

    @Override
    public String toString() {
        if (quantity > 1) {
            return String.format("%dx %s - $%.2f", quantity, item.getName(), getTotalPrice());
        }
        return String.format("%s - $%.2f", item.getName(), item.getPrice());
    }
}
