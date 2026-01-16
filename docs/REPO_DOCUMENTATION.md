# Bria's Heavenly Deli - Comprehensive Repository Documentation

## 📋 Project Overview

**Bria's Heavenly Deli** is a console-based Java application that simulates a deli ordering system where customers can order signature sandwiches, zodiac-themed sandwiches, and add sides like chips and drinks.

---

## 🛠️ Technical Stack

| Component | Technology |
|-----------|------------|
| Language | Java 17 |
| Build Tool | Maven |
| Architecture | Object-Oriented (OOP) |
| Data Storage | File-based receipts (.txt) |

---

## 📁 Project Structure

```
BriasHeavenlyDeli-main/
├── pom.xml                           # Maven configuration
├── receipts/                         # Generated receipt files
│   ├── 20251114-095353.txt
│   └── 20251114-095518.txt
├── src/
│   └── main/
│       ├── README.md                 # Project readme
│       ├── java/com/pluralsight/
│       │   ├── MainApp.java          # Main entry point & console UI
│       │   ├── Menu.java             # Menu management (Zodiac & Signature)
│       │   ├── Order.java            # Order management & pricing
│       │   ├── Receipt.java          # Receipt file generation
│       │   ├── Sandwich.java         # Base sandwich class
│       │   ├── SignatureSandwich.java # Chef's signature sandwiches
│       │   └── ZodiacSandwich.java   # Zodiac-themed sandwiches
│       └── receipts/                 # Additional receipt storage
└── target/                           # Compiled classes
```

---

## 📦 Class Descriptions

### 1. `MainApp.java` (Entry Point)
- **Purpose**: Main console interface handling user interaction
- **Features**:
  - Displays main menu with 9 options (0-8)
  - Handles order building workflow
  - Manages checkout and receipt generation
- **Issues Identified**:
  - ❌ Unused static fields (`scanner`, `currentOrder`)
  - ❌ Unused import (`javax.swing.*`)
  - ❌ Large switch statement (high cyclomatic complexity)
  - ❌ Magic numbers for menu options

### 2. `Sandwich.java` (Base Class)
- **Purpose**: Represents a basic sandwich with customizable toppings
- **Attributes**:
  - `name`, `basePrice`, `size` (default: 8 inches)
  - `breadType` (default: "White"), `toasted` (default: false)
  - Topping lists: `meatToppings`, `cheeseToppings`, `regularToppings`
- **Pricing Logic**:
  - Base price + ($1.00 × meats) + ($0.75 × cheeses)
- **Issues Identified**:
  - ❌ Magic numbers for pricing ($1.00, $0.75)
  - ❌ No ingredient validation or enums

### 3. `ZodiacSandwich.java` (extends Sandwich)
- **Purpose**: Pre-defined sandwiches themed after zodiac signs
- **Signs Supported**: All 12 zodiac signs (Aries through Pisces)
- **Default Config**: 8 inches, White bread, toasted
- **Issues Identified**:
  - ❌ No actual toppings defined for zodiac sandwiches
  - ❌ Fixed price of $8.50 for all sizes

### 4. `SignatureSandwich.java` (extends Sandwich)
- **Purpose**: Chef's signature sandwiches with preset toppings
- **Defined Recipes**:
  - Aries: Buffalo chicken, Pepper jack, Chipotle mayo
  - Taurus: Roast beef, Cheddar, Lettuce, Tomato
  - Leo: Steak slices, Havarti, Truffle aioli
  - Others: Default "House special sauce"
- **Issues Identified**:
  - ❌ Only 3 signatures fully defined (9 incomplete)
  - ❌ Same zodiac names used as Menu class duplicates functionality

### 5. `Menu.java`
- **Purpose**: Stores available sandwiches for ordering
- **Content**: 
  - 12 Zodiac sandwiches
  - 12 Signature sandwiches
- **Issues Identified**:
  - ❌ Redundant menus (Zodiac vs Signature with same names)
  - ❌ No custom sandwich builder option

### 6. `Order.java`
- **Purpose**: Manages current customer order
- **Tracks**: Sandwiches list, chips count, drinks count
- **Pricing**:
  - Chips: $1.50 each
  - Drinks: $2.00 each
- **Issues Identified**:
  - ❌ Magic numbers for chip/drink prices
  - ❌ No drink/chip size options

### 7. `Receipt.java`
- **Purpose**: Generates timestamped receipt files
- **Output Format**: `yyyyMMdd-HHmmss.txt`
- **Location**: `receipts/` folder
- **Issues Identified**:
  - ✅ Well-structured with constants
  - ❌ No view receipts functionality

---

## 🔄 Current User Flow

```
┌─────────────────────────────────────┐
│         MAIN MENU                   │
├─────────────────────────────────────┤
│ 1) View Zodiac Menu                 │
│ 2) Order a Zodiac Sandwich          │
│ 3) View Signature Menu              │
│ 4) Order a Signature Sandwich       │
│ 5) Add Chips                        │
│ 6) Add Drink                        │
│ 7) View Current Order               │
│ 8) Checkout and Save Receipt        │
│ 0) Exit                             │
└─────────────────────────────────────┘
```

---

## 💲 Pricing Structure

| Item | Price |
|------|-------|
| Sandwich Base (8") | $8.50 |
| Meat Topping | $1.00 each |
| Cheese Topping | $0.75 each |
| Chips | $1.50 each |
| Drink | $2.00 each |

---

## 🚨 Known Issues & Technical Debt

### Code Quality Issues
1. **Unused Code**: Static `scanner` and `currentOrder` fields in MainApp
2. **Magic Numbers**: Prices hardcoded throughout
3. **Missing Enums**: No type-safe ingredients/bread types
4. **Incomplete Data**: Only 3 of 12 signature sandwiches fully defined

### UX/Feature Gaps
1. **No Custom Sandwich Builder**: Users cannot customize toppings
2. **No Bread Selection**: Only "White" bread available
3. **No Size Selection**: Fixed at 8 inches
4. **No Receipt Viewing**: Cannot view past receipts in app
5. **No Meal Combo Option**: Sandwich + drink + chips bundle
6. **Plain Console Output**: No colors or formatting

### Architecture Concerns
1. **Menu Redundancy**: Zodiac and Signature menus overlap
2. **Tight Coupling**: MainApp has all business logic
3. **No Input Validation**: Limited error handling

---

## 📈 Improvement Roadmap

See individual issue tickets for detailed implementation plans:
- **ISSUE-001**: Consolidate Menu Structure
- **ISSUE-002**: Create Ingredient Classes
- **ISSUE-003**: Create Order Sandwich Flow
- **ISSUE-004**: Add Console Colors

---

## 🚀 How to Run

```bash
# Compile
mvn compile

# Run
mvn exec:java -Dexec.mainClass="com.pluralsight.MainApp"

# Or run the compiled class
java -cp target/classes com.pluralsight.MainApp
```

---

## 📝 Sample Receipt Output

```
Bria's Heavenly Deli - Receipt
Date: 2025-11-14T09:53:53.292031

Current Order:
1) Scorpio (8 inch)
Bread: White (toasted)
Meats: []
Cheeses: []
Toppings: [House special sauce]
Price: $8.50
------------------
Chips: 2
Drinks: 1
Total: $13.50
Thank you for ordering from Bria's Heavenly Deli
```

---

*Document generated: January 16, 2026*

