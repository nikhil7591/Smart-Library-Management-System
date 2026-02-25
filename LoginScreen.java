package SmartLIbrarySystem;

import java.util.Scanner;
import static SmartLIbrarySystem.ConsoleUtils.*;

public class LoginScreen {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Authentication auth = new Authentication();

    public static void showWelcomeScreen() {
        clearConsole();

        // ASCII art for library
        String[] asciiArt = {
                "  _____                      _     _      _ _                             ",
                " / ____|                    | |   | |    (_) |                            ",
                "| (___  _ __ ___   __ _ _ __| |_  | |     _| |__  _ __ __ _ _ __ _   _   ",
                " \\___ \\| '_ ` _ \\ / _` | '__| __| | |    | | '_ \\| '__/ _` | '__| | | |  ",
                " ____) | | | | | | (_| | |  | |_  | |____| | |_) | | | (_| | |  | |_| |  ",
                "|_____/|_| |_| |_|\\__,_|_|   \\__| |______|_|_.__/|_|  \\__,_|_|   \\__, |  ",
                "                                                                   __/ |  ",
                "                                                                  |___/   ",
                "                                                                          ",
                " __  __                                                   _     _____           _                 ",
                "|  \\/  |                                                 | |   / ____|         | |                ",
                "| \\  / | __ _ _ __   __ _  __ _  ___ _ __ ___   ___ _ __ | |_  | (___  _   _ ___| |_ ___ _ __ ___  ",
                "| |\\/| |/ _` | '_ \\ / _` |/ _` |/ _ \\ '_ ` _ \\ / _ \\ '_ \\| __|  \\___ \\| | | / __| __/ _ \\ '_ ` _ \\ ",
                "| |  | | (_| | | | | (_| | (_| |  __/ | | | | |  __/ | | | |_   ____) | |_| \\__ \\ ||  __/ | | | | |",
                "|_|  |_|\\__,_|_| |_|\\__,_|\\__, |\\___|_| |_| |_|\\___|_| |_|\\__| |_____/ \\__, |___/\\__\\___|_| |_| |_|",
                "                           __/ |                                        __/ |                      ",
                "                          |___/                                        |___/                       "
        };

        for (String line : asciiArt) {
            centerColorText(line, BRIGHT_CYAN);
        }

        System.out.println("\n\n");
        centerColorText(BOLD + "Welcome to the Smart Library Management System" + RESET, BRIGHT_GREEN);
        System.out.println("\n");

        centerText("1. Login as Admin");
        centerText("2. Login as User");
        centerText("3. Continue as Guest");
        centerText("4. Exit");

        System.out.println("\n");
        centerText("Please select an option: ");

        int choice = getIntInput("");

        switch (choice) {
            case 1:
                showAdminLogin();
                break;
            case 2:
                showUserLogin();
                break;
            case 3:
                auth.logout(); // Set as guest
                loadingScreen("GUEST ACCESS", YELLOW);
                break;
            case 4:
                clearConsole();
                centerColorText("Thank you for using the Smart Library Management System!", BRIGHT_GREEN);
                System.exit(0);
                break;
            default:
                error("Invalid choice. Please try again.");
                showWelcomeScreen();
                break;
        }
    }


    public static void showAdminLogin() {
        loginScreen("Admin", PURPLE);

        System.out.print("\n" + BRIGHT_WHITE + "Username: " + RESET);
        String username = scanner.nextLine();

        System.out.print(BRIGHT_WHITE + "Password: " + RESET);
        String password = scanner.nextLine();

        int result = auth.authenticate(username, password, "admin");

        if (result >= 0) {
            success("Login successful! Welcome, " + username + "!");
            loadingScreen("ADMIN PANEL", PURPLE);
        } else {
            error("Invalid credentials. Please try again.");
            pressEnterToContinue();
            showAdminLogin();
        }
    }

    public static void showUserLogin() {
        loginScreen("User", BLUE);

        System.out.print("\n" + BRIGHT_WHITE + "Username: " + RESET);
        String username = scanner.nextLine();

        System.out.print(BRIGHT_WHITE + "Password: " + RESET);
        String password = scanner.nextLine();

        int result = auth.authenticate(username, password, "user");

        if (result >= 0) {
            success("Login successful! Welcome, " + username + "!");
            loadingScreen("USER DASHBOARD", BLUE);
            return;
        } else {
            error("Invalid credentials. Please try again.");

            System.out.print("\n" + BRIGHT_WHITE + "Try again? (y/n): " + RESET);
            String choice = scanner.nextLine();

            if (choice.equalsIgnoreCase("y")) {
                showUserLogin();
            } else {
                showWelcomeScreen();
            }
        }
    }


    public static Authentication getAuth() {
        return auth;
    }

    static int getIntInput(String prompt) {
        int value = 0;
        boolean valid = false;

        while (!valid) {
            if (!prompt.isEmpty()) {
                System.out.print(prompt);
            }

            try {
                value = Integer.parseInt(scanner.nextLine());
                valid = true;
            } catch (Exception e) {
                error("Invalid input. Please enter a number.");
            }
        }

        return value;
    }
}