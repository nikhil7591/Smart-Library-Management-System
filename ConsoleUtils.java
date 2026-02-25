package SmartLIbrarySystem;

import java.util.concurrent.TimeUnit;

public class ConsoleUtils {
    // ANSI color codes
    public static final String RESET = "\u001B[0m";
    public static final String GREEN = "\u001B[32m";
    public static final String BRIGHT_GREEN = "\u001B[92m";
    public static final String CYAN = "\u001B[36m";
    public static final String BRIGHT_CYAN = "\u001B[96m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BRIGHT_YELLOW = "\u001B[93m";
    public static final String PURPLE = "\u001B[35m";
    public static final String BRIGHT_PURPLE = "\u001B[95m";
    public static final String RED = "\u001B[31m";
    public static final String BRIGHT_RED = "\u001B[91m";
    public static final String BLUE = "\u001B[34m";
    public static final String BRIGHT_BLUE = "\u001B[94m";
    public static final String WHITE = "\u001B[37m";
    public static final String BRIGHT_WHITE = "\u001B[97m";

    // Text decoration
    public static final String BOLD = "\u001B[1m";
    public static final String UNDERLINE = "\u001B[4m";

    // Terminal width (adjust for your terminal size)
    private static final int TERMINAL_WIDTH = 80;

    public static void centerText(String text) {
        int padSize = (TERMINAL_WIDTH - text.length()) / 2;
        String pad = " ".repeat(Math.max(0, padSize));
        System.out.println(pad + text);
    }

    public static void centerColorText(String text, String color) {
        int padSize = (TERMINAL_WIDTH - stripAnsi(text).length()) / 2;
        String pad = " ".repeat(Math.max(0, padSize));
        System.out.println(pad + color + text + RESET);
    }

    public static void header(String text, String color) {
        String line = "=".repeat(TERMINAL_WIDTH);
        System.out.println();
        centerColorText(line, color);
        centerColorText(BOLD + text + RESET, color);
        centerColorText(line, color);
        System.out.println();
    }

    public static void loadingScreen(String title, String color) {
        clearConsole();
        header(title, color);
        centerColorText("Loading", color);
        System.out.print(" ".repeat((TERMINAL_WIDTH - 15) / 2));
        for (int i = 0; i < 10; i++) {
            try {
                TimeUnit.MILLISECONDS.sleep(350);
                System.out.print(color + "■" + RESET);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("\n");
    }

    public static void boxedText(String text, String color) {
        String[] lines = text.split("\n");
        int maxLength = 0;

        for (String line : lines) {
            maxLength = Math.max(maxLength, stripAnsi(line).length());
        }

        String border = "+" + "-".repeat(maxLength + 2) + "+";

        centerColorText(border, color);
        for (String line : lines) {
            // Pad line to match maxLength
            int padding = maxLength - stripAnsi(line).length();
            centerColorText("| " + line + " ".repeat(padding) + " |", color);
        }
        centerColorText(border, color);
    }

    public static void menuItem(int number, String text, String color) {
        String item = number + ". " + text;
        int padSize = (TERMINAL_WIDTH - item.length()) / 2;
        String pad = " ".repeat(Math.max(0, padSize));
        System.out.println(pad + color + item + RESET);
    }

    public static void success(String message) {
        System.out.println("\n" + BRIGHT_GREEN + "✓ SUCCESS: " + message + RESET + "\n");
    }

    public static void error(String message) {
        System.out.println("\n" + BRIGHT_RED + "✗ ERROR: " + message + RESET + "\n");
    }

    public static void info(String message) {
        System.out.println("\n" + BRIGHT_CYAN + "ℹ INFO: " + message + RESET + "\n");
    }

    public static void warning(String message) {
        System.out.println("\n" + BRIGHT_YELLOW + "⚠ WARNING: " + message + RESET + "\n");
    }

    public static void clearConsole() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            System.out.println("\n\n\n\n\n\n\n\n\n\n"); // Fallback for environments where clearing isn't possible
        }
    }

    public static void pressEnterToContinue() {
        System.out.println("\n" + BRIGHT_WHITE + "Press Enter to continue..." + RESET);
        try {
            System.in.read();
        } catch (Exception e) {
            // Handle exception
        }
    }


    public static void loginScreen(String role, String color) {
        clearConsole();
        String title = role.toUpperCase() + " LOGIN";
        header(title, color);

        String loginText = "Please enter your credentials to continue";
        centerColorText(loginText, BRIGHT_WHITE);
        System.out.println();
    }

    private static String stripAnsi(String input) {
        return input.replaceAll("\u001B\\[[;\\d]*m", "");
    }
}