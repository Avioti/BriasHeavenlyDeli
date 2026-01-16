package com.pluralsight.ui;

import com.pluralsight.constants.ConsoleColors;
import com.pluralsight.utility.InputHandler;

/**
 * Initial welcome screen displayed when the application starts.
 */
public class WelcomeScreen extends Screen {

    private InputHandler inputHandler;

    public WelcomeScreen(InputHandler inputHandler) {
        this.inputHandler = inputHandler;
    }

    @Override
    public void display() {
        clearScreen();
        printWelcomeBanner();

        System.out.println();
        System.out.println();
        System.out.println(ConsoleColors.WHITE +
            "                                                             \t\t\t\t\t Welcome!" + ConsoleColors.RESET);
        System.out.println();
        System.out.println(ConsoleColors.MAGENTA +
            "                                                   \t\t\t\t\tPress ENTER to start ordering..." + ConsoleColors.RESET);

        inputHandler.waitForEnterSilent();

        // Navigate to home screen
        HomeScreen homeScreen = new HomeScreen(inputHandler);
        homeScreen.display();
    }

    private void printWelcomeBanner() {
        // Stacked ASCII art: "Bria's" centered above "Heavenly Deli"
        String[] banner = {
            "",
            "                                                     ,ggggggggggg,                                d8'",
            "                                                    dP\"\"\"88\"\"\"\"\"\"Y8,                             d8'",
            "                                                    Yb,  88      `8b                            \"\"",
            "                                                     `\"  88      ,8P             gg",
            "                                                         88aaaad8P\"              \"\"",
            "                                                         88\"\"\"\"Y8ba   ,gggggg,   gg     ,gggg,gg    ,g,",
            "                                                         88      `8b  dP\"\"\"\"8I   88    dP\"  \"Y8I   ,8'8,",
            "                                                         88      ,8P ,8'    8I   88   i8'    ,8I  ,8'  Yb",
            "                                                         88_____,d8',dP     Y8,_,88,_,d8,   ,d8b,,8'_   8)",
            "                                                        88888888P\"  8P      `Y88P\"\"Y8P\"Y8888P\"`Y8P' \"YY8P8P",
            " ,ggg,        gg                                                                                   ,gggggggggggg,",
            "dP\"\"Y8b       88                                                             ,dPYb,               dP\"\"\"88\"\"\"\"\"\"Y8b,           ,dPYb,",
            "Yb, `88       88                                                             IP'`Yb               Yb,  88       `8b,          IP'`Yb",
            " `\"  88       88                                                             I8  8I                `\"  88        `8b          I8  8I  gg",
            "     88aaaaaaa88                                                             I8  8'                    88         Y8          I8  8'  \"\"",
            "     88\"\"\"\"\"\"\"88   ,ggg,     ,gggg,gg     ggg    gg    ,ggg,    ,ggg,,ggg,   I8 dP  gg     gg          88         d8  ,ggg,   I8 dP   gg",
            "     88       88  i8\" \"8i   dP\"  \"Y8I    d8\"Yb   88bg i8\" \"8i  ,8\" \"8P\" \"8,  I8dP   I8     8I          88        ,8P i8\" \"8i  I8dP    88",
            "     88       88  I8, ,8I  i8'    ,8I   dP  I8   8I   I8, ,8I  I8   8I   8I  I8P    I8,   ,8I          88       ,8P' I8, ,8I  I8P     88",
            "     88       Y8, `YbadP' ,d8,   ,d8b,,dP   I8, ,8I   `YbadP' ,dP   8I   Yb,,d8b,_ ,d8b, ,d8I          88______,dP'  `YbadP' ,d8b,_ _,88,_",
            "     88       `Y8888P\"Y888P\"Y8888P\"`Y88\"     \"Y8P\"   888P\"Y8888P'   8I   `Y88P'\"Y88P\"\"Y88P\"888        888888888P\"   888P\"Y8888P'\"Y888P\"\"Y8",
            "                                                                                         ,d8I'",
            "                                                                                       ,dP'8I",
            "                                                                                      ,8\"  8I",
            "                                                                                      I8   8I",
            "                                                                                      `8, ,8I",
            "                                                                                       `Y8P\"",
            ""
        };

        for (String line : banner) {
            System.out.println(ConsoleColors.GREEN + line + ConsoleColors.RESET);
        }
    }

    private void clearScreen() {
        // Print empty lines to simulate clear screen
        for (int i = 0; i < 5; i++) {
            System.out.println();
        }
    }
}

