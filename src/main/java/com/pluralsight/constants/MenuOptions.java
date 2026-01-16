package com.pluralsight.constants;

/**
 * Defines all menu options and navigation constants.
 * Centralizes menu option values to avoid magic numbers.
 */
public final class MenuOptions {

    // Prevent instantiation
    private MenuOptions() {}

    // Main Menu Options
    public static final int MAIN_ORDER_SANDWICH = 1;
    public static final int MAIN_ORDER_ZODIAC = 2;
    public static final int MAIN_VIEW_RECEIPTS = 3;
    public static final int MAIN_EXIT = 4;

    // Sandwich Builder Sub-Menu
    public static final int BUILDER_ADD_MEAT = 1;
    public static final int BUILDER_ADD_CHEESE = 2;
    public static final int BUILDER_ADD_TOPPINGS = 3;
    public static final int BUILDER_ADD_SAUCE = 4;
    public static final int BUILDER_SET_TOASTED = 5;
    public static final int BUILDER_FINISH = 6;
    public static final int BUILDER_CANCEL = 0;

    // Order Actions
    public static final int ORDER_ADD_ANOTHER = 1;
    public static final int ORDER_ADD_SIDE = 2;
    public static final int ORDER_ADD_DRINK = 3;
    public static final int ORDER_CHECKOUT = 4;
    public static final int ORDER_CANCEL = 0;

    // Checkout Options
    public static final int CHECKOUT_CONFIRM = 1;
    public static final int CHECKOUT_CONTINUE_SHOPPING = 2;
    public static final int CHECKOUT_CANCEL = 0;

    // Universal
    public static final int CANCEL = 0;
    public static final int GO_BACK = 0;

    // Zodiac Sign Count
    public static final int ZODIAC_COUNT = 12;
}
