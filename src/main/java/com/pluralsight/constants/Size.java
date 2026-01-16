package com.pluralsight.constants;

/**
 * Enum representing sandwich sizes with associated dimensions and pricing.
 */
public enum Size {
    SMALL(4, 5.50, "Small"),
    MEDIUM(8, 7.00, "Medium"),
    LARGE(12, 8.50, "Large");

    private final int inches;
    private final double basePrice;
    private final String displayName;

    Size(int inches, double basePrice, String displayName) {
        this.inches = inches;
        this.basePrice = basePrice;
        this.displayName = displayName;
    }

    public int getInches() {
        return inches;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return String.format("%s (%d\")", displayName, inches);
    }

    /**
     * Get size by index (1-based for menu selection).
     */
    public static Size fromIndex(int index) {
        if (index < 1 || index > values().length) {
            return MEDIUM; // Default to medium
        }
        return values()[index - 1];
    }
}

