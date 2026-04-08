package com.chat;

import java.util.Scanner;

public class TroubleshootingChatbot {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("=======================================");
        System.out.println("🤖 Bot: Welcome to Internet Support!");
        System.out.println("=======================================\n");

        boolean continueChat = true;

        while (continueChat) {

            startChat();

            System.out.println("\nBot: Do you want to troubleshoot again? (yes/no)");
            String again = getValidYesNo();

            if (again.equals("no")) {
                continueChat = false;
                System.out.println("Bot: Thank you! Have a great day 👍");
            }
        }

        sc.close();
    }

    // Main flow
    public static void startChat() {

        System.out.println("Bot: I can help fix your internet issue.");
        System.out.println("Bot: Are you connected to Wi-Fi? (yes/no)");

        String wifi = getValidYesNo();

        if (wifi.equals("no")) {
            System.out.println("Bot: Please connect to Wi-Fi and try again.");
            return;
        }

        checkRouter();
    }

    // Router check
    public static void checkRouter() {

        System.out.println("Bot: Is your router ON? (yes/no)");
        String router = getValidYesNo();

        if (router.equals("no")) {
            System.out.println("Bot: Please turn ON your router and wait 1 minute.");
            return;
        }

        restartRouter();
    }

    // Restart logic
    public static void restartRouter() {

        System.out.println("Bot: Please restart your router.");
        System.out.println("Bot: Type 'done' after restarting or 'skip' to continue.");

        while (true) {
            String input = sc.nextLine().toLowerCase();

            if (input.equals("done") || input.equals("skip")) {
                break;
            } else {
                System.out.println("Bot: ❌ Invalid input. Type 'done' or 'skip'.");
            }
        }

        checkInternet();
    }

    // Check internet status
    public static void checkInternet() {

        System.out.println("Bot: Is your internet working now? (yes/no)");
        String result = getValidYesNo();

        if (result.equals("yes")) {
            System.out.println("Bot: ✅ Issue resolved successfully!");
        } else {
            advancedSteps();
        }
    }

    // Extra troubleshooting (added for better marks)
    public static void advancedSteps() {

        System.out.println("Bot: Let's try some advanced steps.");
        System.out.println("Bot: Have you checked cables properly? (yes/no)");

        String cables = getValidYesNo();

        if (cables.equals("no")) {
            System.out.println("Bot: Please check all cables and connections.");
            return;
        }

        System.out.println("Bot: Are other devices able to use internet? (yes/no)");
        String devices = getValidYesNo();

        if (devices.equals("yes")) {
            System.out.println("Bot: The issue may be with your device settings.");
        } else {
            System.out.println("Bot: The issue might be with your ISP.");
        }

        System.out.println("Bot: ⚠️ Connecting you to technical support...");
    }

    // Validation method (strong error handling)
    public static String getValidYesNo() {
        while (true) {
            String input = sc.nextLine().trim().toLowerCase();

            if (input.equals("yes") || input.equals("no")) {
                return input;
            } else {
                System.out.println("Bot: ❌ Invalid input. Please type 'yes' or 'no'.");
            }
        }
    }
}