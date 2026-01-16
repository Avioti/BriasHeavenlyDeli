package com.pluralsight.utility;

import com.pluralsight.inventory.Ingredient;
import com.pluralsight.inventory.Ingredient.IngredientCategory;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Loads inventory data from external files.
 * Supports CSV format for ingredient definitions.
 */
public class InventoryLoader {

    private static final String INVENTORY_FILE = "src/main/resources/inventory.csv";

    /**
     * Loads ingredients from the inventory CSV file.
     * CSV format: name,price,category
     */
    public static List<Ingredient> loadIngredients() {
        List<Ingredient> ingredients = new ArrayList<>();
        File file = new File(INVENTORY_FILE);

        if (!file.exists()) {
            return ingredients;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean isFirstLine = true;

            while ((line = reader.readLine()) != null) {
                // Skip header row
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                Ingredient ingredient = parseIngredientLine(line);
                if (ingredient != null) {
                    ingredients.add(ingredient);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading inventory: " + e.getMessage());
        }

        return ingredients;
    }

    /**
     * Parses a single CSV line into an Ingredient.
     */
    private static Ingredient parseIngredientLine(String line) {
        if (line == null || line.trim().isEmpty()) {
            return null;
        }

        String[] parts = line.split(",");
        if (parts.length < 3) {
            return null;
        }

        try {
            String name = parts[0].trim();
            double price = Double.parseDouble(parts[1].trim());
            IngredientCategory category = parseCategory(parts[2].trim());

            return new Ingredient(name, price, category);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /**
     * Parses a category string into an IngredientCategory enum.
     */
    private static IngredientCategory parseCategory(String category) {
        switch (category.toUpperCase()) {
            case "MEAT":
                return IngredientCategory.MEAT;
            case "CHEESE":
                return IngredientCategory.CHEESE;
            case "TOPPING":
                return IngredientCategory.TOPPING;
            case "SAUCE":
                return IngredientCategory.SAUCE;
            default:
                return IngredientCategory.TOPPING;
        }
    }
}

