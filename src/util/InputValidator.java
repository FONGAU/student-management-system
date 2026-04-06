package util;

import java.util.Scanner;

/**
 * Utility class for validating and reading user input.
 * Handles invalid input gracefully to prevent crashes.
 */
public class InputValidator {

    /**
     * Reads a non-empty string from the user.
     */
    public static String readString(Scanner scanner, String prompt) {
        String input;
        do {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("  [!] Input cannot be empty. Please try again.");
            }
        } while (input.isEmpty());
        return input;
    }

    /**
     * Reads a valid integer within a given range from the user.
     */
    public static int readInt(Scanner scanner, String prompt, int min, int max) {
        int value;
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                value = Integer.parseInt(input);
                if (value < min || value > max) {
                    System.out.println("  [!] Value must be between " + min + " and " + max + ".");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("  [!] Invalid number. Please enter a valid integer.");
            }
        }
    }

    /**
     * Reads a registration number in the expected format (e.g., REG001).
     */
    public static String readRegNo(Scanner scanner, String prompt) {
        String regNo;
        do {
            regNo = readString(scanner, prompt);
            if (regNo.length() < 2) {
                System.out.println("  [!] Registration number is too short. Try again.");
                regNo = "";
            }
        } while (regNo.isEmpty());
        return regNo.toUpperCase();
    }

    /**
     * Asks the user a yes/no confirmation question.
     */
    public static boolean confirmAction(Scanner scanner, String message) {
        System.out.print(message + " (y/n): ");
        String input = scanner.nextLine().trim().toLowerCase();
        return input.equals("y") || input.equals("yes");
    }
}
