# Bria's Heavenly Deli - Issue Tracker

## ✅ RESTRUCTURE COMPLETE

The application has been restructured following the Chez-Boriken pattern. All issues have been implemented.

## 📋 Completed Issues

| ID | Title | Priority | Status | Dependencies |
|----|-------|----------|--------|--------------|
| [ISSUE-001](issues/ISSUE-001-Consolidate-Menu.md) | Consolidate Menu Structure | 🔴 High | ✅ Complete | ISSUE-003 |
| [ISSUE-002](issues/ISSUE-002-Create-Ingredient-Classes.md) | Create Ingredient Classes | 🔴 High | ✅ Complete | None |
| [ISSUE-003](issues/ISSUE-003-Create-Order-Sandwich-Flow.md) | Create Order Sandwich Flow | 🔴 High | ✅ Complete | ISSUE-002 |
| [ISSUE-004](issues/ISSUE-004-Add-Console-Colors.md) | Add Console Colors | 🟡 Medium | ✅ Complete | None |

---

## 🎉 New Project Structure

```
src/main/java/com/pluralsight/
├── Application.java              # Entry point ✅
├── constants/
│   ├── ConsoleColors.java        # ANSI color codes ✅
│   ├── MenuOptions.java          # Menu navigation constants ✅
│   ├── Size.java                 # Sandwich size enum ✅
│   └── BreadType.java            # Bread type enum ✅
├── core/
│   └── Orderable.java            # Interface for orderable items ✅
├── inventory/
│   ├── Food.java                 # Base class for food items ✅
│   ├── Drink.java                # Drink item class ✅
│   ├── Side.java                 # Side item class ✅
│   ├── Ingredient.java           # Ingredient class ✅
│   └── InventoryHandler.java     # Manages available ingredients ✅
├── order/
│   ├── Order.java                # Customer order management ✅
│   └── OrderItem.java            # Individual order items ✅
├── products/
│   ├── Sandwich.java             # Base sandwich class ✅
│   ├── SandwichBuilder.java      # Builder pattern for sandwiches ✅
│   └── ZodiacSandwich.java       # Zodiac-themed sandwiches ✅
├── ui/
│   ├── Screen.java               # Base screen class ✅
│   ├── WelcomeScreen.java        # Initial welcome screen ✅
│   ├── HomeScreen.java           # Main menu screen ✅
│   ├── SandwichScreen.java       # Custom sandwich builder ✅
│   ├── ZodiacScreen.java         # Zodiac sandwich selection ✅
│   ├── AddItemScreen.java        # Add sides/drinks screen ✅
│   ├── CheckoutScreen.java       # Checkout process ✅
│   └── ReceiptScreen.java        # View past receipts ✅
└── utility/
    ├── InputHandler.java         # User input processing ✅
    ├── ReceiptManager.java       # Receipt file management ✅
    └── InventoryLoader.java      # Load inventory from CSV ✅
```

---

## 📊 Issue Summary

### ISSUE-001: Consolidate Menu Structure
**Goal**: Simplify main menu from 9 options to 4 streamlined options
- Order Sandwich Meal
- Order Zodiac Sandwich  
- View Receipts
- Exit

### ISSUE-002: Create Ingredient Classes
**Goal**: Create type-safe classes for all sandwich components
- BreadType enum (White, Wheat, Rye, Wrap)
- SandwichSize enum (4", 8", 12")
- Meat, Cheese, Topping, Sauce enums
- Side and Drink classes

### ISSUE-003: Create Order Sandwich Flow
**Goal**: Implement step-by-step ordering workflow
1. Choose bread
2. Choose size
3. Choose toppings
4. Choose toasted
5. Add side (optional)
6. Add drink (optional)

### ISSUE-004: Add Console Colors
**Goal**: Implement color scheme for better UX
- 🟢 Green: Headers, borders
- 🩷 Pink: Bullet points, menu numbers
- ⚪ White: Body text

---

## 🏷️ Labels Reference

| Label | Description |
|-------|-------------|
| `enhancement` | New feature or improvement |
| `ux` | User experience related |
| `refactor` | Code restructuring |
| `architecture` | Structural changes |
| `feature` | New functionality |
| `ui` | User interface changes |

---

*Last Updated: January 16, 2026*

