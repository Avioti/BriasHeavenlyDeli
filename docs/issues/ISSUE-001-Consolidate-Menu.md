# ISSUE-001: Consolidate Menu Structure
*Created: January 16, 2026*

---

- ISSUE-003: Create Order Sandwich Flow (dependency)
## 📎 Related Issues

`enhancement`, `ux`, `refactor`
## 🏷️ Labels

**High** - Core UX improvement
## 📌 Priority

- [ ] Invalid input handled gracefully
- [ ] Exit properly closes application
- [ ] View Receipts lists and displays receipts
- [ ] Order Zodiac Sandwich shows all 12 options
- [ ] Order Sandwich Meal leads to custom builder
- [ ] All 4 menu options work correctly
## 🧪 Testing Checklist

- `Menu.java` - May need updates for consolidated display
- `MainApp.java` - Major refactor of main loop and menu
## 📁 Files to Modify

- Checkout option
- Add drink prompt
- Add sides prompt
- Sandwich selection/customization
Each sandwich option should include the complete flow:
### Step 5: Integrate Order Flow

Reduce from 9 cases to 4 streamlined cases.
### Step 4: Update Switch Statement

```
}
    // Display list and allow selection
    File[] files = folder.listFiles((dir, name) -> name.endsWith(".txt"));
    File folder = new File("receipts");
private static void viewReceipts(Scanner scanner) {
```java
### Step 3: Implement Receipt Viewer

Create a dedicated method to display the new consolidated menu.
### Step 2: Refactor displayMainMenu()

```
}
    // ...
    private static final int MENU_EXIT = 4;
    private static final int MENU_VIEW_RECEIPTS = 3;
    private static final int MENU_ORDER_ZODIAC = 2;
    private static final int MENU_ORDER_SANDWICH = 1;
public class MainApp {
```java
### Step 1: Create Menu Constants

## 🔧 Implementation Steps

- [ ] Move "Checkout" into the order flows
- [ ] Remove "View Current Order" (shown during checkout)
- [ ] Remove standalone "Add Chips" and "Add Drink" (moved to order flows)
- [ ] Remove "View Signature Menu" and "Order Signature Sandwich" (merged into option 1)
- [ ] Remove separate "View Zodiac Menu" (merged into option 2)
### AC-6: Remove Redundant Options

- [ ] Clean exit with thank you message
- [ ] If order in progress, asks to confirm abandoning order
- [ ] Confirms if user wants to exit
### AC-5: Option 4 - Exit

- [ ] Shows receipt content in console
- [ ] Allows user to select and view a specific receipt
- [ ] Lists all receipt files in the `receipts/` folder
### AC-4: Option 3 - View Receipts

- [ ] Includes prompts for sides and drinks after selection
- [ ] Allows selection by number
- [ ] Displays all 12 zodiac sandwiches in a single view
### AC-3: Option 2 - Order Zodiac Sandwich

- [ ] Includes prompts for sides (chips) and drinks
- [ ] Allows building a sandwich from scratch with all options
- [ ] Leads to custom sandwich builder flow (see ISSUE-003)
### AC-2: Option 1 - Order Sandwich Meal

- [ ] Remove magic numbers from switch statements
- [ ] Create constants for menu options in MainApp
### AC-1: New Menu Constants

## 📝 Acceptance Criteria

```
╚═══════════════════════════════════════╝
║  4) Exit                              ║
║  3) View Receipts                     ║
║  2) Order Zodiac Sandwich             ║
║  1) Order Sandwich Meal               ║
╠═══════════════════════════════════════╣
║    BRIA'S HEAVENLY DELI               ║
╔═══════════════════════════════════════╗
```
## ✅ Proposed State (4 Options)

```
0) Exit
8) Checkout and Save Receipt
7) View Current Order
6) Add Drink
5) Add Chips
4) Order a Signature Sandwich
3) View Signature Menu
2) Order a Zodiac Sandwich
1) View Zodiac Menu
```
## 📊 Current State (9 Options)

Reduce menu complexity and create a more intuitive ordering flow.
## 🎯 Objective

Simplify the main menu from 9 options to 4 streamlined options for better user experience.
## 📋 Summary


