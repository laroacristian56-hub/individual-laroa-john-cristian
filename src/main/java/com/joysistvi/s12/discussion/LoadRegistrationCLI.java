
package com.joysistvi.s12.discussion;

import java.util.Scanner;

public class LoadRegistrationCLI {

    static Scanner scanner = new Scanner(System.in);
    static boolean running = true;

    public static void main(String[] args) {
        dialUssdCode();
        scanner.close();
    }

    public static void dialUssdCode() {
        System.out.println("Dial *143# to access Globe Services");
        System.out.print("Enter USSD Code: ");

        String ussdCode = scanner.nextLine().trim();

        if ("*143#".equals(ussdCode)) {
            promptMainMenu();
        } else {
            System.out.println("Invalid USSD code. Program terminated.");
        }
    }

    public static void promptMainMenu() {
        while (running) {
            clearScreen();

            System.out.println("        * Load Registration *");
            System.out.println("    [1] Go+");
            System.out.println("    [2] Go");
            System.out.println("    [3] GoEXTRA");
            System.out.println("    [4] UNLI 5G");
            System.out.println("    [5] ALLNET");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1:
                    goPlusPromo();
                    break;

                case 2:
                    goPromo();
                    break;

                case 3:
                    goExtraPromo();
                    break;

                case 4:
                    unli5GPromo();
                    break;

                case 5:
                    allNetPromo();
                    break;

                case 0:
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }


    public static void goPlusPromo() {
        while (running) {
            clearScreen();

            System.out.println("*** Go+ Promos ***");
            System.out.println("[1] Go+99");
            System.out.println("[2] Go+129");
            System.out.println("[3] Go+149");
            System.out.println("[4] Back");
            System.out.println("[0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1:
                    promoDetailsMenu(
                            "Go+99",
                            "Get 8 GB for all sites + 8GB"
                    );
                    break;

                case 2:
                    promoDetailsMenu(
                            "Go+129",
                            "Promo details not provided by the instructor."
                    );
                    break;

                case 3:
                    promoDetailsMenu(
                            "Go+149",
                            "Promo details not provided by the instructor."
                    );
                    break;

                case 4:
                    return;

                case 0:
                    running = false;
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }


    public static void goPromo() {
        while (running) {
            clearScreen();

            System.out.println("*** Go Promos ***");
            System.out.println("[1] Go50");
            System.out.println("[2] Go90");
            System.out.println("[3] Go120");
            System.out.println("[4] Back");
            System.out.println("[0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1:
                    promoDetailsMenu(
                            "Go50",
                            "Promo details not provided by the instructor."
                    );
                    break;

                case 2:
                    promoDetailsMenu(
                            "Go90",
                            "Promo details not provided by the instructor."
                    );
                    break;

                case 3:
                    promoDetailsMenu(
                            "Go120",
                            "Promo details not provided by the instructor."
                    );
                    break;

                case 4:
                    return;

                case 0:
                    running = false;
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }


    public static void goExtraPromo() {
        while (running) {
            clearScreen();

            System.out.println("*** GoEXTRA Promos ***");
            System.out.println("[1] GoEXTRA99");
            System.out.println("[2] GoEXTRA129");
            System.out.println("[3] GoEXTRA149");
            System.out.println("[4] Back");
            System.out.println("[0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1:
                    promoDetailsMenu(
                            "GoEXTRA99",
                            "Promo details not provided by the instructor."
                    );
                    break;

                case 2:
                    promoDetailsMenu(
                            "GoEXTRA129",
                            "Promo details not provided by the instructor."
                    );
                    break;

                case 3:
                    promoDetailsMenu(
                            "GoEXTRA149",
                            "Promo details not provided by the instructor."
                    );
                    break;

                case 4:
                    return;

                case 0:
                    running = false;
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }


    public static void unli5GPromo() {
        while (running) {
            clearScreen();

            System.out.println("*** UNLI 5G Promos ***");
            System.out.println("[1] UNLI 5G 99");
            System.out.println("[2] UNLI 5G 149");
            System.out.println("[3] UNLI 5G 199");
            System.out.println("[4] Back");
            System.out.println("[0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1:
                    promoDetailsMenu(
                            "UNLI 5G 99",
                            "Promo details not provided by the instructor."
                    );
                    break;

                case 2:
                    promoDetailsMenu(
                            "UNLI 5G 149",
                            "Promo details not provided by the instructor."
                    );
                    break;

                case 3:
                    promoDetailsMenu(
                            "UNLI 5G 199",
                            "Promo details not provided by the instructor."
                    );
                    break;

                case 4:
                    return;

                case 0:
                    running = false;
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }


    public static void allNetPromo() {
        while (running) {
            clearScreen();

            System.out.println("*** ALLNET Promos ***");
            System.out.println("[1] ALLNET99");
            System.out.println("[2] ALLNET149");
            System.out.println("[3] ALLNET199");
            System.out.println("[4] Back");
            System.out.println("[0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1:
                    promoDetailsMenu(
                            "ALLNET99",
                            "Promo details not provided by the instructor."
                    );
                    break;

                case 2:
                    promoDetailsMenu(
                            "ALLNET149",
                            "Promo details not provided by the instructor."
                    );
                    break;

                case 3:
                    promoDetailsMenu(
                            "ALLNET199",
                            "Promo details not provided by the instructor."
                    );
                    break;

                case 4:
                    return;

                case 0:
                    running = false;
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }


    public static void promoDetailsMenu(
            String promoName, String description) {

        while (running) {
            clearScreen();

            System.out.println("*** " + promoName + " Promo ***");
            System.out.println("-> " + description);
            System.out.println("[1] Subscribe");
            System.out.println("[2] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1:
                    System.out.println(
                            "You are now subscribed to " + promoName
                    );
                    running = false;
                    return;

                case 2:
                    running = false;
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }


    public static int getInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(
                        "Invalid input. Please enter a number."
                );
            }
        }
    }


    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
