package com.pluralsight;

import com.pluralsight.ui.WelcomeScreen;
import com.pluralsight.utility.InputHandler;

/**
 * Entry point for Bria's Heavenly Deli application.
 * Initializes the application and launches the welcome screen.
 */
public class Application {

    public static void main(String[] args) {
        InputHandler inputHandler = new InputHandler();

        WelcomeScreen welcomeScreen = new WelcomeScreen(inputHandler);
        welcomeScreen.display();

        inputHandler.close();
    }
}
