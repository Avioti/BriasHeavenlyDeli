package com.pluralsight.inventory;

/**
 * Represents a side item (chips, cookies, etc.).
 */
public class Side extends Food {

    public static final double CHIPS_PRICE = 1.50;
    public static final double COOKIE_PRICE = 1.25;
    public static final double APPLE_SLICES_PRICE = 1.00;

    private SideType type;

    public Side(SideType type) {
        super(type.getDisplayName(), type.getPrice());
        this.type = type;
    }

    public SideType getType() {
        return type;
    }

    @Override
    public String getDisplayString() {
        return String.format("%s - $%.2f", type.getDisplayName(), getPrice());
    }

    /**
     * Enum for available side types.
     */
    public enum SideType {
        CHIPS("Chips", CHIPS_PRICE),
        COOKIE("Cookie", COOKIE_PRICE),
        APPLE_SLICES("Apple Slices", APPLE_SLICES_PRICE);

        private final String displayName;
        private final double price;

        SideType(String displayName, double price) {
            this.displayName = displayName;
            this.price = price;
        }

        public String getDisplayName() {
            return displayName;
        }

        public double getPrice() {
            return price;
        }

        public static SideType fromIndex(int index) {
            if (index < 1 || index > values().length) {
                return null;
            }
            return values()[index - 1];
        }
    }
}

