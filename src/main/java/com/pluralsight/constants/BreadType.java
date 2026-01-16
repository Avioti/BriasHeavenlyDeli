package com.pluralsight.constants;

/**
 * Enum representing available bread types for sandwiches.
 */
public enum BreadType {
    WHITE("White"),
    WHEAT("Wheat"),
    RYE("Rye"),
    WRAP("Wrap");

    private final String displayName;

    BreadType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }

    /**
     * Get bread type by index (1-based for menu selection).
     */
    public static BreadType fromIndex(int index) {
        if (index < 1 || index > values().length) {
            return WHITE; // Default to white
        }
        return values()[index - 1];
    }
}

