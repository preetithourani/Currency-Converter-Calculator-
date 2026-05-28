import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * CurrencyCalculatorApp — Dual-function console application.
 * Features: Multi-currency converter (10+ pairs) + Basic calculator.
 * Run directly in IntelliJ IDEA or VS Code (no external libraries needed).
 */
public class CurrencyCalculatorApp {

    static Scanner scanner = new Scanner(System.in);

    // ── Fixed conversion rates relative to USD ──────────────────────────────
    static Map<String, Double> rates = new HashMap<>();

    static {
        rates.put("USD", 1.0);
        rates.put("EUR", 0.92);
        rates.put("GBP", 0.79);
        rates.put("PKR", 278.50);
        rates.put("INR", 83.10);
        rates.put("SAR", 3.75);
        rates.put("AED", 3.67);
        rates.put("JPY", 149.50);
        rates.put("CAD", 1.36);
        rates.put("AUD", 1.53);
        rates.put("CNY", 7.24);
    }

    // ── Application entry point ─────────────────────────────────────────────
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║   Currency Converter & Calculator    ║");
        System.out.println("╚══════════════════════════════════════╝");

        boolean running = true;
        while (running) {
            System.out.println("\n── Main Menu ──────────────────────────");
            System.out.println("  1. Currency Converter");
            System.out.println("  2. Calculator");
            System.out.println("  3. Exit");
            System.out.print("Select option: ");

            int choice = readInt();
            switch (choice) {
                case 1 -> currencyConverter();
                case 2 -> calculator();
                case 3 -> {
                    System.out.println("\nGoodbye! Have a great day.");
                    running = false;
                }
                default -> System.out.println("[!] Invalid option. Please enter 1, 2, or 3.");
            }
        }
        scanner.close();
    }

    // ── Currency Converter ──────────────────────────────────────────────────
    static void currencyConverter() {
        System.out.println("\n── Currency Converter ─────────────────");
        System.out.println("Available currencies:");
        System.out.println("  USD  EUR  GBP  PKR  INR");
        System.out.println("  SAR  AED  JPY  CAD  AUD  CNY");

        // Read source currency
        System.out.print("\nFrom currency: ");
        String from = scanner.next().toUpperCase();
        if (!rates.containsKey(from)) {
            System.out.println("[!] Currency '" + from + "' not supported.");
            return;
        }

        // Read target currency
        System.out.print("To   currency: ");
        String to = scanner.next().toUpperCase();
        if (!rates.containsKey(to)) {
            System.out.println("[!] Currency '" + to + "' not supported.");
            return;
        }

        // Read amount
        System.out.print("Amount in " + from + ": ");
        double amount = readDouble();
        if (amount < 0) {
            System.out.println("[!] Amount cannot be negative.");
            return;
        }

        // Convert: source → USD → target
        double inUSD   = amount / rates.get(from);
        double result  = inUSD * rates.get(to);

        System.out.printf("%n  %.2f %s  =  %.4f %s%n", amount, from, result, to);
    }

    // ── Basic Calculator ────────────────────────────────────────────────────
    static void calculator() {
        System.out.println("\n── Calculator ─────────────────────────");
        System.out.println("Operations:");
        System.out.println("  1. Addition       (+)");
        System.out.println("  2. Subtraction    (-)");
        System.out.println("  3. Multiplication (×)");
        System.out.println("  4. Division       (÷)");
        System.out.print("Select operation: ");

        int op = readInt();
        if (op < 1 || op > 4) {
            System.out.println("[!] Invalid operation. Choose 1–4.");
            return;
        }

        System.out.print("Enter first number : ");
        double a = readDouble();
        System.out.print("Enter second number: ");
        double b = readDouble();

        // Perform chosen operation
        switch (op) {
            case 1 -> System.out.printf("  %.4f + %.4f = %.4f%n", a, b, a + b);
            case 2 -> System.out.printf("  %.4f - %.4f = %.4f%n", a, b, a - b);
            case 3 -> System.out.printf("  %.4f × %.4f = %.4f%n", a, b, a * b);
            case 4 -> {
                // Guard against division by zero
                if (b == 0) {
                    System.out.println("[!] Error: Division by zero is not allowed.");
                } else {
                    System.out.printf("  %.4f ÷ %.4f = %.4f%n", a, b, a / b);
                }
            }
        }
    }

    // ── Helper: safely read an integer ─────────────────────────────────────
    static int readInt() {
        try {
            return Integer.parseInt(scanner.next().trim());
        } catch (NumberFormatException e) {
            System.out.println("[!] Invalid input — expected a whole number.");
            return -1;   // sentinel value triggers default/invalid branch
        }
    }

    // ── Helper: safely read a decimal number ───────────────────────────────
    static double readDouble() {
        try {
            return Double.parseDouble(scanner.next().trim());
        } catch (NumberFormatException e) {
            System.out.println("[!] Invalid input — expected a numeric value.");
            return -1;   // caller checks for negative / re-prompts if needed
        }
    }
}
