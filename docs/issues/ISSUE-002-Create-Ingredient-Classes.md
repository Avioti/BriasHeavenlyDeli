# ISSUE-002: Create Ingredient Classes

## 📋 Summary
Create proper domain classes for ingredients, bread types, sizes, and other sandwich components to replace hardcoded strings and magic numbers.

## 🎯 Objective
Implement type-safe enums and classes for all sandwich ingredients following OOP best practices and SOLID principles.

## 📊 Current State
- Toppings are raw `String` values in `ArrayList`
- No validation on ingredient names
- Bread types hardcoded as strings
- Sizes hardcoded as integers with no validation
- Prices are magic numbers scattered throughout code

## ✅ Proposed State
Create a well-organized ingredient system with:
- Enums for fixed options (bread, size)
- Classes for ingredients with pricing
- Interfaces for common behavior

## 📝 Acceptance Criteria

### AC-1: Create BreadType Enum
- [ ] Create `BreadType.java` enum
- [ ] Include: WHITE, WHEAT, RYE, WRAP
- [ ] Each type has a display name

### AC-2: Create SandwichSize Enum
- [ ] Create `SandwichSize.java` enum
- [ ] Include: SMALL (4"), MEDIUM (8"), LARGE (12")
- [ ] Each size has inches and base price modifier

### AC-3: Create Ingredient Base Class/Interface
- [ ] Create `Ingredient.java` interface or abstract class
- [ ] Properties: name, price, category
- [ ] Method: `getPrice()`, `getName()`, `getCategory()`

### AC-4: Create Meat Class
- [ ] Create `Meat.java` class implementing Ingredient
- [ ] Predefined meats: STEAK, HAM, SALAMI, ROAST_BEEF, CHICKEN, BACON, TURKEY
- [ ] Each has name and price

### AC-5: Create Cheese Class
- [ ] Create `Cheese.java` class implementing Ingredient
- [ ] Predefined cheeses: AMERICAN, PROVOLONE, CHEDDAR, SWISS, PEPPER_JACK, MOZZARELLA
- [ ] Each has name and price

### AC-6: Create Topping Class
- [ ] Create `Topping.java` class implementing Ingredient
- [ ] FREE toppings: LETTUCE, PEPPERS, ONIONS, TOMATOES, JALAPENOS, CUCUMBERS, PICKLES, GUACAMOLE, MUSHROOMS
- [ ] PREMIUM toppings with extra cost

### AC-7: Create Sauce Class
- [ ] Create `Sauce.java` class implementing Ingredient
- [ ] Options: MAYO, MUSTARD, KETCHUP, RANCH, THOUSAND_ISLANDS, VINAIGRETTE, CHIPOTLE_MAYO, TRUFFLE_AIOLI

### AC-8: Create Side Class
- [ ] Create `Side.java` enum or class
- [ ] Options: CHIPS, COOKIE, APPLE_SLICES
- [ ] Each has name and price

### AC-9: Create Drink Class
- [ ] Create `Drink.java` enum or class
- [ ] Options: SMALL, MEDIUM, LARGE
- [ ] Flavors: COLA, LEMONADE, ICED_TEA, WATER, ORANGE_JUICE
- [ ] Each size has a price

### AC-10: Create Pricing Constants
- [ ] Create `PricingConstants.java` class
- [ ] All prices defined as named constants
- [ ] No magic numbers in code

## 🔧 Implementation Plan

### New Package Structure
```
com.pluralsight/
├── MainApp.java
├── Menu.java
├── Order.java
├── Receipt.java
├── Sandwich.java
├── SignatureSandwich.java
├── ZodiacSandwich.java
└── ingredients/
    ├── Ingredient.java (interface)
    ├── BreadType.java (enum)
    ├── SandwichSize.java (enum)
    ├── Meat.java
    ├── Cheese.java
    ├── Topping.java
    ├── Sauce.java
    ├── Side.java
    └── Drink.java
```

### Sample Implementation

#### BreadType.java
```java
package com.pluralsight.ingredients;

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
}
```

#### SandwichSize.java
```java
package com.pluralsight.ingredients;

public enum SandwichSize {
    SMALL(4, 5.50),
    MEDIUM(8, 7.00),
    LARGE(12, 8.50);

    private final int inches;
    private final double basePrice;

    SandwichSize(int inches, double basePrice) {
        this.inches = inches;
        this.basePrice = basePrice;
    }

    public int getInches() { return inches; }
    public double getBasePrice() { return basePrice; }
}
```

#### Ingredient.java
```java
package com.pluralsight.ingredients;

public interface Ingredient {
    String getName();
    double getPrice();
    String getCategory();
}
```

#### Meat.java
```java
package com.pluralsight.ingredients;

public enum Meat implements Ingredient {
    STEAK("Steak", 1.50),
    HAM("Ham", 1.00),
    SALAMI("Salami", 1.00),
    ROAST_BEEF("Roast Beef", 1.25),
    CHICKEN("Chicken", 1.00),
    BACON("Bacon", 1.50),
    TURKEY("Turkey", 1.00),
    BUFFALO_CHICKEN("Buffalo Chicken", 1.50);

    private final String name;
    private final double price;

    Meat(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String getName() { return name; }
    
    @Override
    public double getPrice() { return price; }
    
    @Override
    public String getCategory() { return "Meat"; }
}
```

### Step-by-Step Implementation
1. Create `ingredients` package
2. Create `Ingredient` interface
3. Create `BreadType` enum
4. Create `SandwichSize` enum
5. Create `Meat` enum implementing Ingredient
6. Create `Cheese` enum implementing Ingredient
7. Create `Topping` enum implementing Ingredient
8. Create `Sauce` enum implementing Ingredient
9. Create `Side` enum
10. Create `Drink` class with size and flavor
11. Update `Sandwich.java` to use new ingredient classes
12. Update `Order.java` to use Side and Drink classes
13. Update `SignatureSandwich.java` with proper ingredients
14. Update `ZodiacSandwich.java` with proper ingredients

## 📁 Files to Create
- `src/main/java/com/pluralsight/ingredients/Ingredient.java`
- `src/main/java/com/pluralsight/ingredients/BreadType.java`
- `src/main/java/com/pluralsight/ingredients/SandwichSize.java`
- `src/main/java/com/pluralsight/ingredients/Meat.java`
- `src/main/java/com/pluralsight/ingredients/Cheese.java`
- `src/main/java/com/pluralsight/ingredients/Topping.java`
- `src/main/java/com/pluralsight/ingredients/Sauce.java`
- `src/main/java/com/pluralsight/ingredients/Side.java`
- `src/main/java/com/pluralsight/ingredients/Drink.java`

## 📁 Files to Modify
- `Sandwich.java` - Use new ingredient types
- `SignatureSandwich.java` - Use new ingredient enums
- `ZodiacSandwich.java` - Use new ingredient enums
- `Order.java` - Use Side and Drink classes

## 🧪 Testing Checklist
- [ ] All enums compile and load correctly
- [ ] Ingredient interface implemented by all ingredient types
- [ ] Sandwich class works with new ingredient types
- [ ] Pricing calculates correctly with new structure
- [ ] Existing functionality preserved

## 📌 Priority
**High** - Foundation for other features

## 🏷️ Labels
`enhancement`, `architecture`, `new-feature`

## 📎 Related Issues
- ISSUE-003: Create Order Sandwich Flow (depends on this)

---

*Created: January 16, 2026*

