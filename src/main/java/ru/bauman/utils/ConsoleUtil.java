package ru.bauman.utils;

public final class ConsoleUtil {
    private ConsoleUtil() {
    }

    public static void printHeader(String title) {
        System.out.println(title);
        System.out.println("============================================================");
    }

    public static void printSubHeader(String title) {
        System.out.println(title);
        System.out.println("---------------------------------------------");
    }

    public static void printDivider() {
        System.out.println("---------------------------------------------");
    }

    public static void printSuccess(String message) {
        System.out.printf("✅ %s%n", message);
    }

    public static void printError(String message) {
        System.out.printf("🛑 %s%n", message);
    }
}
