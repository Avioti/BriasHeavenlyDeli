# ISSUE-004: Add Console Colors

## 📋 Summary
Add ANSI color codes to the console output for a more visually appealing and user-friendly experience.

## 🎯 Objective
Implement a color scheme with:
- **Green**: Menu headers and borders
- **Pink/Magenta**: Bullet points and highlights
- **White**: Regular text

## 📊 Current State
- Plain black and white console output
- No visual hierarchy
- Hard to distinguish sections

## ✅ Proposed State
- Colorful, organized console output
- Clear visual separation between sections
- Better readability and user experience

## 📝 Acceptance Criteria

### AC-1: Create ConsoleColors Utility Class
- [ ] Create `ConsoleColors.java` with ANSI escape codes
- [ ] Include colors: GREEN, PINK/MAGENTA, WHITE, RESET
- [ ] Include styles: BOLD, UNDERLINE
- [ ] Utility methods for easy color application

### AC-2: Apply Green to Headers/Borders
- [ ] Main menu title in green
- [ ] Section headers in green
- [ ] Box borders in green
- [ ] Confirmation messages in green

### AC-3: Apply Pink/Magenta to Bullet Points
- [ ] Menu option numbers in pink
- [ ] List bullets in pink
- [ ] Ingredient markers in pink
- [ ] Price highlights in pink

### AC-4: Keep White for Body Text
- [ ] Menu option descriptions in white
- [ ] Ingredient names in white
- [ ] Order summary text in white
- [ ] Regular prompts in white

### AC-5: Additional Color Accents
- [ ] Error messages in RED
- [ ] Success confirmations in GREEN
- [ ] Totals/prices in YELLOW
- [ ] Running totals in CYAN

## 🎨 Color Scheme Reference

```
┌─────────────────────────────────────┐
│ Color        │ ANSI Code │ Usage   │
├─────────────────────────────────────┤
│ GREEN        │ \u001B[32m│ Headers │
│ MAGENTA/PINK │ \u001B[35m│ Bullets │
│ WHITE        │ \u001B[37m│ Text    │
│ RED          │ \u001B[31m│ Errors  │
│ YELLOW       │ \u001B[33m│ Prices  │
│ CYAN         │ \u001B[36m│ Totals  │
│ BOLD         │ \u001B[1m │ Emphasis│
│ RESET        │ \u001B[0m │ Clear   │
└─────────────────────────────────────┘
```

## 🔧 Implementation Plan

### Step 1: Create ConsoleColors.java
```java
package com.pluralsight;

/**
 * ANSI color codes for console output styling.
 */
public class ConsoleColors {
    // Reset
    public static final String RESET = "\u001B[0m";
    
    // Regular Colors
    public static final String BLACK = "\u001B[30m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String MAGENTA = "\u001B[35m"; // Pink
    public static final String CYAN = "\u001B[36m";
    public static final String WHITE = "\u001B[37m";
    
    // Bold/Bright Colors
    public static final String BRIGHT_GREEN = "\u001B[92m";
    public static final String BRIGHT_MAGENTA = "\u001B[95m"; // Bright Pink
    public static final String BRIGHT_WHITE = "\u001B[97m";
    
    // Styles
    public static final String BOLD = "\u001B[1m";
    public static final String UNDERLINE = "\u001B[4m";
    
    // Convenience methods
    public static String green(String text) {
        return GREEN + text + RESET;
    }
    
    public static String pink(String text) {
        return MAGENTA + text + RESET;
    }
    
    public static String white(String text) {
        return WHITE + text + RESET;
    }
    
    public static String error(String text) {
        return RED + text + RESET;
    }
    
    public static String success(String text) {
        return GREEN + text + RESET;
    }
    
    public static String price(String text) {
        return YELLOW + text + RESET;
    }
    
    public static String header(String text) {
        return BOLD + GREEN + text + RESET;
    }
    
    public static String bullet(String text) {
        return MAGENTA + "• " + WHITE + text + RESET;
    }
    
    public static String menuOption(int number, String description) {
        return MAGENTA + "  " + number + ") " + WHITE + description + RESET;
    }
}
```

### Step 2: Create Console UI Helper
```java
package com.pluralsight;

/**
 * Helper class for formatted console output.
 */
public class ConsoleUI {
    private static final String BORDER_CHAR = "═";
    private static final int DEFAULT_WIDTH = 45;
    
    public static void printHeader(String title) {
        String border = repeatChar(BORDER_CHAR, DEFAULT_WIDTH);
        System.out.println(ConsoleColors.GREEN + border);
        System.out.println(centerText(title, DEFAULT_WIDTH));
        System.out.println(border + ConsoleColors.RESET);
    }
    
    public static void printSubHeader(String title) {
        String line = repeatChar("─", DEFAULT_WIDTH);
        System.out.println(ConsoleColors.GREEN + title);
        System.out.println(line + ConsoleColors.RESET);
    }
    
    public static void printMenuOption(int number, String description) {
        System.out.println(ConsoleColors.menuOption(number, description));
    }
    
    public static void printBullet(String text) {
        System.out.println(ConsoleColors.bullet(text));
    }
    
    public static void printError(String message) {
        System.out.println(ConsoleColors.RED + "✗ " + message + ConsoleColors.RESET);
    }
    
    public static void printSuccess(String message) {
        System.out.println(ConsoleColors.GREEN + "✓ " + message + ConsoleColors.RESET);
    }
    
    public static void printPrice(String label, double amount) {
        System.out.println(ConsoleColors.WHITE + label + ": " + 
                          ConsoleColors.YELLOW + String.format("$%.2f", amount) + 
                          ConsoleColors.RESET);
    }
    
    public static void printTotal(double amount) {
        String line = repeatChar("─", DEFAULT_WIDTH);
        System.out.println(ConsoleColors.GREEN + line + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BOLD + ConsoleColors.WHITE + "TOTAL: " + 
                          ConsoleColors.YELLOW + String.format("$%.2f", amount) + 
                          ConsoleColors.RESET);
    }
    
    private static String repeatChar(String ch, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) sb.append(ch);
        return sb.toString();
    }
    
    private static String centerText(String text, int width) {
        int padding = (width - text.length()) / 2;
        return repeatChar(" ", padding) + text;
    }
}
```

### Step 3: Update MainApp.java
Replace plain `System.out.println()` calls with colored versions:

```java
// Before:
System.out.println("Main Menu:");
System.out.println("1) View Zodiac Menu");

// After:
ConsoleUI.printHeader("BRIA'S HEAVENLY DELI");
ConsoleUI.printMenuOption(1, "Order Sandwich Meal");
ConsoleUI.printMenuOption(2, "Order Zodiac Sandwich");
ConsoleUI.printMenuOption(3, "View Receipts");
ConsoleUI.printMenuOption(4, "Exit");
```

### Sample Colored Output
```
╔═══════════════════════════════════════════╗ (GREEN)
║      🥪 BRIA'S HEAVENLY DELI 🥪           ║ (GREEN + WHITE)
╠═══════════════════════════════════════════╣ (GREEN)
║                                           ║
║   1) Order Sandwich Meal                  ║ (PINK number, WHITE text)
║   2) Order Zodiac Sandwich                ║ (PINK number, WHITE text)
║   3) View Receipts                        ║ (PINK number, WHITE text)
║   4) Exit                                 ║ (PINK number, WHITE text)
║                                           ║
╚═══════════════════════════════════════════╝ (GREEN)

Select option: _
```

### Order Summary Example
```
═══════════════════════════════════════════ (GREEN)
         📋 ORDER SUMMARY                   (GREEN)
═══════════════════════════════════════════ (GREEN)

• Custom Sandwich (8" Wheat)       $10.25   (PINK bullet, WHITE text, YELLOW price)
• Chips                             $1.50   (PINK bullet, WHITE text, YELLOW price)
• Medium Lemonade                   $2.50   (PINK bullet, WHITE text, YELLOW price)

─────────────────────────────────────────── (GREEN)
TOTAL:                             $14.25   (WHITE label, YELLOW price)
═══════════════════════════════════════════ (GREEN)

✓ Order added successfully!                 (GREEN)
```

## ⚠️ Windows Compatibility Note

Windows Command Prompt may not support ANSI colors by default. Add this check:

```java
public class ConsoleColors {
    private static final boolean COLORS_ENABLED;
    
    static {
        // Enable ANSI colors on Windows 10+
        String os = System.getProperty("os.name").toLowerCase();
        if (os.contains("windows")) {
            // Try to enable ANSI support
            try {
                new ProcessBuilder("cmd", "/c", "chcp 65001").inheritIO().start().waitFor();
            } catch (Exception e) {
                // Ignore - colors might still work
            }
        }
        COLORS_ENABLED = !System.getProperty("os.name").toLowerCase().contains("windows")
                         || System.getenv("TERM") != null
                         || System.getenv("WT_SESSION") != null; // Windows Terminal
    }
    
    public static String apply(String color, String text) {
        return COLORS_ENABLED ? (color + text + RESET) : text;
    }
}
```

**Alternative for Windows**: Run in Windows Terminal or add the following to enable ANSI:
```java
// At the start of main()
if (System.getProperty("os.name").toLowerCase().contains("windows")) {
    // Enable ANSI escape codes on Windows
    try {
        new ProcessBuilder("cmd", "/c", "").inheritIO().start().waitFor();
    } catch (Exception ignored) {}
}
```

## 📁 Files to Create
- `src/main/java/com/pluralsight/ConsoleColors.java`
- `src/main/java/com/pluralsight/ConsoleUI.java`

## 📁 Files to Modify
- `MainApp.java` - Use ConsoleUI for output
- `Menu.java` - Use ConsoleUI for menu display
- `Order.java` - Use ConsoleUI for order display
- `OrderFlow.java` - Use ConsoleUI throughout flow

## 🧪 Testing Checklist
- [ ] Colors display correctly on Windows Terminal
- [ ] Colors display correctly on Linux/Mac terminals
- [ ] Fallback works for non-ANSI terminals
- [ ] All menu headers are green
- [ ] All bullet points/numbers are pink
- [ ] All body text is white/readable
- [ ] Error messages display in red
- [ ] Success messages display in green
- [ ] Prices display in yellow

## 📌 Priority
**Medium** - UX enhancement

## 🏷️ Labels
`enhancement`, `ux`, `ui`

## 📎 Related Issues
- ISSUE-001: Consolidate Menu (apply colors to new menu)
- ISSUE-003: Create Order Sandwich Flow (apply colors to flow)

---

*Created: January 16, 2026*

