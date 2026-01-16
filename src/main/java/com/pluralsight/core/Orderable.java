package com.pluralsight.core;

/**
 * Interface for items that can be ordered.
 * Provides common contract for all orderable items.
 */
public interface Orderable {

    /**
     * Gets the name of the item.
     */
    String getName();

    /**
     * Gets the price of the item.
     */
    double getPrice();

    /**
     * Gets a display string for receipts and order summaries.
     */
    String getDisplayString();
}
