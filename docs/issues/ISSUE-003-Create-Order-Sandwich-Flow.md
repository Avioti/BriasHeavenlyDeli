# ISSUE-003: Create Order Sandwich Flow

## 📋 Summary
Implement a complete sandwich ordering workflow that allows customers to customize their sandwich step-by-step, then optionally add sides and drinks.

## 🎯 Objective
Create an intuitive, guided ordering experience for both custom sandwiches and zodiac sandwiches.

## 📊 Current State
- Users can only select pre-made sandwiches
- No customization of bread, size, or toppings
- Sides (chips) and drinks added separately from sandwich ordering
- No meal combination option

## ✅ Proposed State
A step-by-step ordering flow:
1. Choose bread type
2. Choose size
3. Choose toppings (meats, cheeses, veggies, sauces)
4. Choose if toasted
5. Add side (optional)
6. Add drink (optional)
7. Review and confirm or continue shopping

## 📝 Acceptance Criteria

### AC-1: Custom Sandwich Flow (Option 1 from Menu)

#### Step 1: Bread Selection
- [ ] Display bread options: White, Wheat, Rye, Wrap
- [ ] User selects by number
- [ ] Default to White if invalid input

#### Step 2: Size Selection
- [ ] Display sizes with prices:
  - 4" (Small) - $5.50
  - 8" (Medium) - $7.00
  - 12" (Large) - $8.50
- [ ] User selects by number
- [ ] Default to Medium if invalid input

#### Step 3: Meat Selection
- [ ] Display available meats with prices
- [ ] Allow multiple selections
- [ ] Option to skip (no meat)
- [ ] Show running total

#### Step 4: Cheese Selection
- [ ] Display available cheeses with prices
- [ ] Allow multiple selections
- [ ] Option to skip (no cheese)
- [ ] Show running total

#### Step 5: Topping Selection
- [ ] Display free toppings (vegetables)
- [ ] Allow multiple selections
- [ ] Option to skip

#### Step 6: Sauce Selection
- [ ] Display available sauces
- [ ] Allow multiple selections
- [ ] Option to skip

#### Step 7: Toasted Option
- [ ] Ask: "Would you like it toasted? (yes/no)"
- [ ] Default to no if invalid input

#### Step 8: Side Selection
- [ ] Ask: "Would you like to add a side?"
- [ ] Display options: Chips ($1.50), Cookie ($1.25), None
- [ ] Add selected side to order

#### Step 9: Drink Selection
- [ ] Ask: "Would you like to add a drink?"
- [ ] Display size options: Small ($2.00), Medium ($2.50), Large ($3.00)
- [ ] If yes, show flavor options
- [ ] Add selected drink to order

#### Step 10: Review & Confirm
- [ ] Display complete sandwich summary
- [ ] Show itemized price breakdown
- [ ] Options: 
  - Confirm and add to order
  - Start over
  - Cancel

### AC-2: Zodiac Sandwich Flow (Option 2 from Menu)

#### Step 1: Display Zodiac Menu
- [ ] Show all 12 zodiac sandwiches with descriptions
- [ ] Include preset ingredients for each
- [ ] Show price

#### Step 2: Select Zodiac Sandwich
- [ ] User selects by number (1-12)
- [ ] Option 0 to cancel

#### Step 3-6: Same as Custom Flow
- [ ] Add side option
- [ ] Add drink option
- [ ] Review and confirm

### AC-3: Order Summary Integration
- [ ] After adding sandwich, show updated order total
- [ ] Ask: "Order another sandwich or checkout?"
- [ ] Options:
  1. Order another custom sandwich
  2. Order another zodiac sandwich
  3. Checkout
  4. Cancel entire order

## 🔧 Implementation Plan

### New Classes/Methods Needed

#### SandwichBuilder.java
```java
public class SandwichBuilder {
    private BreadType bread;
    private SandwichSize size;
    private List<Meat> meats;
    private List<Cheese> cheeses;
    private List<Topping> toppings;
    private List<Sauce> sauces;
    private boolean toasted;

    public SandwichBuilder() { /* initialize lists */ }
    
    public SandwichBuilder withBread(BreadType bread) { ... }
    public SandwichBuilder withSize(SandwichSize size) { ... }
    public SandwichBuilder addMeat(Meat meat) { ... }
    public SandwichBuilder addCheese(Cheese cheese) { ... }
    public SandwichBuilder addTopping(Topping topping) { ... }
    public SandwichBuilder addSauce(Sauce sauce) { ... }
    public SandwichBuilder toasted(boolean toasted) { ... }
    
    public Sandwich build() { ... }
    public double calculatePrice() { ... }
}
```

#### OrderFlow.java
```java
public class OrderFlow {
    private Scanner scanner;
    private Order currentOrder;
    
    public OrderFlow(Scanner scanner, Order order) { ... }
    
    public void startCustomSandwichFlow() { ... }
    public void startZodiacSandwichFlow() { ... }
    
    private BreadType selectBread() { ... }
    private SandwichSize selectSize() { ... }
    private List<Meat> selectMeats() { ... }
    private List<Cheese> selectCheeses() { ... }
    private List<Topping> selectToppings() { ... }
    private List<Sauce> selectSauces() { ... }
    private boolean selectToasted() { ... }
    private Side selectSide() { ... }
    private Drink selectDrink() { ... }
    
    private void displaySandwichSummary(Sandwich sandwich) { ... }
    private boolean confirmOrder() { ... }
}
```

### Sample Flow Output

```
═══════════════════════════════════════
    🥪 BUILD YOUR SANDWICH
═══════════════════════════════════════

Step 1: Choose Your Bread
─────────────────────────
  1) White
  2) Wheat
  3) Rye
  4) Wrap
  
Select bread (1-4): 2

✓ Wheat bread selected!

Step 2: Choose Your Size
─────────────────────────
  1) 4" Small  - $5.50
  2) 8" Medium - $7.00
  3) 12" Large - $8.50
  
Select size (1-3): 2

✓ 8" Medium selected!

Step 3: Choose Your Meats
─────────────────────────
  1) Steak      +$1.50
  2) Ham        +$1.00
  3) Salami     +$1.00
  4) Roast Beef +$1.25
  5) Chicken    +$1.00
  6) Bacon      +$1.50
  7) Turkey     +$1.00
  
Enter numbers separated by commas (or 0 for none): 2,6

✓ Ham, Bacon added!
Running total: $9.50

Step 4: Choose Your Cheeses
───────────────────────────
  1) American    +$0.75
  2) Provolone   +$0.75
  3) Cheddar     +$0.75
  4) Swiss       +$0.75
  5) Pepper Jack +$0.75
  
Enter numbers separated by commas (or 0 for none): 3

✓ Cheddar added!
Running total: $10.25

Step 5: Choose Your Toppings (FREE)
───────────────────────────────────
  1) Lettuce     6) Pickles
  2) Tomatoes    7) Cucumbers
  3) Onions      8) Mushrooms
  4) Peppers     9) Guacamole
  5) Jalapeños
  
Enter numbers separated by commas (or 0 for none): 1,2,3

✓ Lettuce, Tomatoes, Onions added!

Step 6: Choose Your Sauces
──────────────────────────
  1) Mayo             5) Ranch
  2) Mustard          6) Chipotle Mayo
  3) Ketchup          7) Truffle Aioli
  4) Vinaigrette
  
Enter numbers separated by commas (or 0 for none): 1,2

✓ Mayo, Mustard added!

Step 7: Toasted?
────────────────
Would you like it toasted? (yes/no): yes

✓ Toasted!

═══════════════════════════════════════
    🥪 YOUR SANDWICH
═══════════════════════════════════════
8" Wheat (toasted)
• Ham
• Bacon
• Cheddar
• Lettuce, Tomatoes, Onions
• Mayo, Mustard

Sandwich Total: $10.25
═══════════════════════════════════════

Step 8: Add a Side?
───────────────────
  1) Chips        $1.50
  2) Cookie       $1.25
  3) Apple Slices $1.00
  0) No thanks

Select (0-3): 1

✓ Chips added!

Step 9: Add a Drink?
────────────────────
  1) Small  $2.00
  2) Medium $2.50
  3) Large  $3.00
  0) No thanks

Select (0-3): 2

Select flavor:
  1) Cola
  2) Lemonade
  3) Iced Tea
  4) Water
  5) Orange Juice

Select (1-5): 2

✓ Medium Lemonade added!

═══════════════════════════════════════
    📋 ORDER SUMMARY
═══════════════════════════════════════
1x Custom Sandwich (8" Wheat)   $10.25
1x Chips                         $1.50
1x Medium Lemonade               $2.50
───────────────────────────────────────
TOTAL:                          $14.25
═══════════════════════════════════════

What would you like to do?
  1) Add another sandwich
  2) Checkout
  3) Cancel order

Select (1-3): 
```

## 📁 Files to Create
- `src/main/java/com/pluralsight/SandwichBuilder.java`
- `src/main/java/com/pluralsight/OrderFlow.java`

## 📁 Files to Modify
- `MainApp.java` - Integrate new order flows
- `Order.java` - Support new Side and Drink classes
- `Menu.java` - Update display methods

## 🧪 Testing Checklist
- [ ] Custom sandwich flow completes successfully
- [ ] Zodiac sandwich flow completes successfully
- [ ] All ingredient selections work
- [ ] Running total updates correctly
- [ ] Side and drink additions work
- [ ] Order summary displays correctly
- [ ] Cancel at any step works
- [ ] Invalid input handled gracefully
- [ ] Multiple sandwiches can be added

## 📌 Priority
**High** - Core feature

## 🏷️ Labels
`enhancement`, `feature`, `ux`

## 📎 Dependencies
- ISSUE-002: Create Ingredient Classes (must complete first)

## 📎 Related Issues
- ISSUE-001: Consolidate Menu (uses this flow)

---

*Created: January 16, 2026*

