package com.pluralsight.products;

import com.pluralsight.constants.BreadType;
import com.pluralsight.constants.Size;
import com.pluralsight.inventory.Ingredient;
import com.pluralsight.inventory.Ingredient.IngredientCategory;

/**
 * Represents a zodiac-themed sandwich with preset configurations.
 * Each zodiac sign has a unique Caribbean-inspired sandwich.
 */
public class ZodiacSandwich extends Sandwich {

    private static final double ZODIAC_BASE_PRICE = 8.50;
    private String zodiacSign;
    private String breadOption1;
    private String breadOption2;

    public ZodiacSandwich(String zodiacSign) {
        super(getMenuNameForSign(zodiacSign));
        this.zodiacSign = zodiacSign;

        // Default configuration
        setSize(Size.MEDIUM);
        setBreadType(BreadType.WHITE);
        setToasted(true);

        // Add ingredients based on sign
        initializeIngredients(zodiacSign);
    }

    private static String getMenuNameForSign(String sign) {
        if (sign == null) {
            return "Zodiac Special";
        }

        switch (sign.trim().toLowerCase()) {
            case "aries":
                return "Aries - Spicy Jerk Chicken Sandwich";
            case "taurus":
                return "Taurus - Oxtail Grilled Cheese";
            case "gemini":
                return "Gemini - Cuban Medianoche";
            case "cancer":
                return "Cancer - Smothered Turkey Gravy Sandwich";
            case "leo":
                return "Leo - Caribbean Chopped Cheesesteak";
            case "virgo":
                return "Virgo - Blackened Catfish Sandwich";
            case "libra":
                return "Libra - Pernil Sandwich";
            case "scorpio":
                return "Scorpio - Hot Honey Fried Chicken Sandwich";
            case "sagittarius":
                return "Sagittarius - Birria Grilled Cheese";
            case "capricorn":
                return "Capricorn - BBQ Brisket Sandwich";
            case "aquarius":
                return "Aquarius - Fried Plantain Veggie Sandwich";
            case "pisces":
                return "Pisces - Salmon Croquette Sandwich";
            default:
                return "Zodiac Special (" + sign + ")";
        }
    }

    private void initializeIngredients(String sign) {
        if (sign == null) {
            addSauce(new Ingredient("House Special Sauce", 0.00, IngredientCategory.SAUCE));
            return;
        }

        switch (sign.trim().toLowerCase()) {
            case "aries":
                // Spicy Jerk Chicken Sandwich - Brioche or Coco Bread
                breadOption1 = "Brioche";
                breadOption2 = "Coco Bread";
                addMeat(new Ingredient("Jerk Chicken", 1.50, IngredientCategory.MEAT));
                addCheese(new Ingredient("Pepper Jack Cheese", 0.75, IngredientCategory.CHEESE));
                addTopping(new Ingredient("Mango Slaw", 0.00, IngredientCategory.TOPPING));
                addTopping(new Ingredient("Pineapple Slaw", 0.00, IngredientCategory.TOPPING));
                addSauce(new Ingredient("Jerk Aioli", 0.00, IngredientCategory.SAUCE));
                break;

            case "taurus":
                // Oxtail Grilled Cheese - Texas Toast
                breadOption1 = "Texas Toast";
                breadOption2 = "";
                addMeat(new Ingredient("Braised Oxtail", 2.00, IngredientCategory.MEAT));
                addCheese(new Ingredient("Cheddar Cheese", 0.75, IngredientCategory.CHEESE));
                addCheese(new Ingredient("Mozzarella Cheese", 0.75, IngredientCategory.CHEESE));
                addTopping(new Ingredient("Caramelized Onions", 0.00, IngredientCategory.TOPPING));
                addSauce(new Ingredient("Butter", 0.00, IngredientCategory.SAUCE));
                break;

            case "gemini":
                // Cuban Medianoche - Sweet Cuban Bread
                breadOption1 = "Sweet Cuban Bread";
                breadOption2 = "";
                addMeat(new Ingredient("Roast Pork", 1.50, IngredientCategory.MEAT));
                addMeat(new Ingredient("Ham", 1.00, IngredientCategory.MEAT));
                addCheese(new Ingredient("Swiss Cheese", 0.75, IngredientCategory.CHEESE));
                addTopping(new Ingredient("Pickles", 0.00, IngredientCategory.TOPPING));
                addSauce(new Ingredient("Mustard", 0.00, IngredientCategory.SAUCE));
                break;

            case "cancer":
                // Smothered Turkey Gravy Sandwich - Potato Bread or White Bread
                breadOption1 = "Potato Bread";
                breadOption2 = "White Bread";
                addMeat(new Ingredient("Roasted Turkey", 1.50, IngredientCategory.MEAT));
                addTopping(new Ingredient("Caramelized Onions", 0.00, IngredientCategory.TOPPING));
                addTopping(new Ingredient("Black Pepper", 0.00, IngredientCategory.TOPPING));
                addSauce(new Ingredient("Brown Gravy", 0.00, IngredientCategory.SAUCE));
                break;

            case "leo":
                // Caribbean Chopped Cheesesteak - Hero Roll
                breadOption1 = "Hero Roll";
                breadOption2 = "";
                addMeat(new Ingredient("Chopped Beef", 1.75, IngredientCategory.MEAT));
                addCheese(new Ingredient("Pepper Jack Cheese", 0.75, IngredientCategory.CHEESE));
                addTopping(new Ingredient("Fried Onions", 0.00, IngredientCategory.TOPPING));
                addTopping(new Ingredient("Fried Peppers", 0.00, IngredientCategory.TOPPING));
                addTopping(new Ingredient("Jerk Seasoning", 0.00, IngredientCategory.TOPPING));
                addSauce(new Ingredient("Garlic Mayo", 0.00, IngredientCategory.SAUCE));
                break;

            case "virgo":
                // Blackened Catfish Sandwich - Brioche Bun or Whole Wheat Bun
                breadOption1 = "Brioche Bun";
                breadOption2 = "Whole Wheat Bun";
                addMeat(new Ingredient("Blackened Catfish", 1.75, IngredientCategory.MEAT));
                addTopping(new Ingredient("Lettuce", 0.00, IngredientCategory.TOPPING));
                addTopping(new Ingredient("Tomato", 0.00, IngredientCategory.TOPPING));
                addSauce(new Ingredient("Remoulade", 0.00, IngredientCategory.SAUCE));
                break;

            case "libra":
                // Pernil Sandwich - Soft Roll
                breadOption1 = "Soft Roll";
                breadOption2 = "";
                addMeat(new Ingredient("Roasted Pork Shoulder", 1.75, IngredientCategory.MEAT));
                addTopping(new Ingredient("Lettuce", 0.00, IngredientCategory.TOPPING));
                addTopping(new Ingredient("Salt", 0.00, IngredientCategory.TOPPING));
                addSauce(new Ingredient("Garlic Mojo", 0.00, IngredientCategory.SAUCE));
                break;

            case "scorpio":
                // Hot Honey Fried Chicken Sandwich - Brioche Bun
                breadOption1 = "Brioche Bun";
                breadOption2 = "";
                addMeat(new Ingredient("Fried Chicken", 1.50, IngredientCategory.MEAT));
                addTopping(new Ingredient("Pickles", 0.00, IngredientCategory.TOPPING));
                addSauce(new Ingredient("Hot Honey", 0.00, IngredientCategory.SAUCE));
                addSauce(new Ingredient("Spicy Mayo", 0.00, IngredientCategory.SAUCE));
                break;

            case "sagittarius":
                // Birria Grilled Cheese - Bolillo or Sourdough
                breadOption1 = "Bolillo";
                breadOption2 = "Sourdough";
                addMeat(new Ingredient("Birria Beef", 2.00, IngredientCategory.MEAT));
                addCheese(new Ingredient("Oaxaca Cheese", 0.75, IngredientCategory.CHEESE));
                addCheese(new Ingredient("Mozzarella Cheese", 0.75, IngredientCategory.CHEESE));
                addSauce(new Ingredient("Consomme", 0.00, IngredientCategory.SAUCE));
                break;

            case "capricorn":
                // BBQ Brisket Sandwich - Brioche Bun
                breadOption1 = "Brioche Bun";
                breadOption2 = "";
                addMeat(new Ingredient("Smoked Brisket", 2.00, IngredientCategory.MEAT));
                addTopping(new Ingredient("Pickles", 0.00, IngredientCategory.TOPPING));
                addTopping(new Ingredient("Black Pepper", 0.00, IngredientCategory.TOPPING));
                addSauce(new Ingredient("BBQ Sauce", 0.00, IngredientCategory.SAUCE));
                break;

            case "aquarius":
                // Fried Plantain Veggie Sandwich - Ciabatta or Pan Sobao
                breadOption1 = "Ciabatta";
                breadOption2 = "Pan Sobao";
                addTopping(new Ingredient("Fried Plantains", 0.50, IngredientCategory.TOPPING));
                addTopping(new Ingredient("Black Bean Spread", 0.00, IngredientCategory.TOPPING));
                addTopping(new Ingredient("Avocado", 0.50, IngredientCategory.TOPPING));
                addTopping(new Ingredient("Pickled Red Onions", 0.00, IngredientCategory.TOPPING));
                addSauce(new Ingredient("Olive Oil", 0.00, IngredientCategory.SAUCE));
                break;

            case "pisces":
                // Salmon Croquette Sandwich - Potato Bun
                breadOption1 = "Potato Bun";
                breadOption2 = "";
                addMeat(new Ingredient("Salmon Croquettes", 1.75, IngredientCategory.MEAT));
                addTopping(new Ingredient("Shredded Lettuce", 0.00, IngredientCategory.TOPPING));
                addTopping(new Ingredient("Lemon", 0.00, IngredientCategory.TOPPING));
                addSauce(new Ingredient("Remoulade", 0.00, IngredientCategory.SAUCE));
                addSauce(new Ingredient("Tartar Sauce", 0.00, IngredientCategory.SAUCE));
                break;

            default:
                addSauce(new Ingredient("House Special Sauce", 0.00, IngredientCategory.SAUCE));
        }
    }

    public String getZodiacSign() {
        return zodiacSign;
    }

    public String getBreadOption1() {
        return breadOption1;
    }

    public String getBreadOption2() {
        return breadOption2;
    }

    /**
     * Gets the bread options as a formatted string.
     */
    public String getBreadOptions() {
        if (breadOption2 == null || breadOption2.isEmpty()) {
            return breadOption1;
        }
        return breadOption1 + " or " + breadOption2;
    }

    /**
     * Gets all zodiac sign names.
     */
    public static String[] getAllSigns() {
        return new String[] {
            "Aries", "Taurus", "Gemini", "Cancer",
            "Leo", "Virgo", "Libra", "Scorpio",
            "Sagittarius", "Capricorn", "Aquarius", "Pisces"
        };
    }
}

