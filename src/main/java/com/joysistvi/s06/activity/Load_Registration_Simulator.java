package com.joysistvi.s06.activity;

import java.util.Scanner;

public class Load_Registration_Simulator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String ussdcode = "";
        int choice = 0;

        do {
            System.out.println("===================================");
            System.out.println("Dial *123# to access Smart Services");
            System.out.println("===================================");
            System.out.printf("\nEnter USSD Code: ");
            ussdcode = input.nextLine();

        } while (!"*123#".equals(ussdcode));

        System.out.println("|=================================|");
        System.out.println("       Load Registration");
        System.out.println("|=================================|");

        System.out.println("[1] POWER ALL");
        System.out.println("[2] UNLI 5G");
        System.out.println("[3] DAILY DATA");
        System.out.println("[4] MAGIC DATA");
        System.out.println("[5] ALL DATA");

        System.out.printf("\nEnter a choice: ");
        choice = input.nextInt();

        switch (choice) {
            case 1:
                choice = 0;
                System.out.println("|=================================|");
                System.out.println("    *** POWER ALL PROMOS ***");
                System.out.println("|=================================|");

                System.out.println("[1] Power All 59");
                System.out.println("[2] Power All 99");
                System.out.println("[3] Power All 109");

                System.out.print("Enter a choice: ");
                choice = input.nextInt();

                switch (choice) {
                    case 1:
                        choice = 0;
                        System.out.println("|=================================|");
                        System.out.println("    *** POWER ALL 59 PROMO ***");
                        System.out.println("|=================================|");
                        System.out.println("--> Get 4GB app bundle + 5GB data + 2GB 5G");
                        System.out.println("[1] Subscribe");
                        System.out.println("[2] Exit");

                        System.out.print("Enter a choice: ");
                        choice = input.nextInt();
                        if (choice == 1) {
                            System.out.println("You are now subscribed to POWER ALL 59 PROMO");
                        } else {
                            return;
                        }
                        break;
                    case 2:
                        System.out.println("|=================================|");
                        System.out.println("    *** POWER ALL 99 PROMO ***");
                        System.out.println("|=================================|");
                        System.out.println("--> Get 8GB app bundle + 10GB data + 4GB 5G");
                        System.out.println("[1] Subscribe");
                        System.out.println("[2] Exit");

                        System.out.print("Enter a choice: ");
                        choice = input.nextInt();
                        if (choice == 1) {
                            System.out.println("You are now subscribed to POWER ALL 99 PROMO");
                        } else {
                            return;
                        }
                        break;
                    case 3:
                        System.out.println("|=================================|");
                        System.out.println("    *** POWER ALL 109 PROMO ***");
                        System.out.println("|=================================|");
                        System.out.println("--> Get 16GB app bundle + 20GB data + 8GB 5G");
                        System.out.println("[1] Subscribe");
                        System.out.println("[2] Exit");

                        System.out.print("Enter a choice: ");
                        choice = input.nextInt();
                        if (choice == 1) {
                            System.out.println("You are now subscribed to POWER ALL 109 PROMO");
                        } else {
                            return;
                        }
                        break;
                    default:
                        System.out.println("|=================================|");
                        System.out.println("    *** Invalid Choice ***");
                        System.out.println("|=================================|");

                }
                break;
            case 2:
                choice = 0;
                System.out.println("|=================================|");
                System.out.println("     *** UNLI 5G PROMOS ***");
                System.out.println("|=================================|");

                System.out.println("[1] UNLI 5G+ 55");
                System.out.println("[2] UNLI 5G+ 115");
                System.out.println("[3] UNLI 5G+ 225");

                System.out.print("Enter a choice: ");
                choice = input.nextInt();

                    switch (choice) {
                        case 1:
                            choice = 0;
                            System.out.println("|=================================|");
                            System.out.println("    *** UNLI 5G+ 55 PROMO ***");
                            System.out.println("|=================================|");
                            System.out.println("--> Get unlimited 5G + 5GB 4G data");
                            System.out.println("[1] Subscribe");
                            System.out.println("[2] Exit");

                            System.out.print("Enter a choice: ");
                            choice = input.nextInt();
                            if (choice == 1) {
                                System.out.println("You are now subscribed to UNLI 5G+ 55 PROMO");
                            } else {
                                return;
                            }
                            break;
                        case 2:
                            choice = 0;
                            System.out.println("|=================================|");
                            System.out.println("    *** UNLI 5G+ 155 PROMO ***");
                            System.out.println("|=================================|");
                            System.out.println("--> Get unlimited 5G + 10GB 4G data");
                            System.out.println("[1] Subscribe");
                            System.out.println("[2] Exit");

                            System.out.print("Enter a choice: ");
                            choice = input.nextInt();
                            if (choice == 1) {
                                System.out.println("You are now subscribed to UNLI 5G+ 155 PROMO");
                            } else {
                                return;
                            }
                            break;
                        case 3:
                            choice = 0;
                            System.out.println("|=================================|");
                            System.out.println("    *** UNLI 5G+ 225 PROMO ***");
                            System.out.println("|=================================|");
                            System.out.println("--> Get unlimited 5G + 25GB 4G data");
                            System.out.println("[1] Subscribe");
                            System.out.println("[2] Exit");

                            System.out.print("Enter a choice: ");
                            choice = input.nextInt();
                            if (choice == 1) {
                                System.out.println("You are now subscribed to UNLI 5G+ 225 PROMO");
                            } else {
                                return;
                            }
                            break;
                    };

                break;
            case 3:
                choice = 0;
                System.out.println("|=================================|");
                System.out.println("    *** DAILY DATA PROMOS ***");
                System.out.println("|=================================|");

                System.out.println("[1] 1GB / 3 Days - P50");
                System.out.println("[2] 1GB / 7 Days - P105");
                System.out.println("[3] 1GB / 15 Days - P200");

                System.out.print("Enter a choice: ");
                choice = input.nextInt();

                    switch (choice) {
                        case 1:
                            choice = 0;
                            System.out.println("|=================================|");
                            System.out.println(" *** 1GB / 3 Days - P50 PROMO ***");
                            System.out.println("|=================================|");
                            System.out.println("--> Get 1GB 4G data valid for 3 days");
                            System.out.println("[1] Subscribe");
                            System.out.println("[2] Exit");

                            System.out.print("Enter a choice: ");
                            choice = input.nextInt();
                            if (choice == 1) {
                                System.out.println("You are now subscribed to 1GB / 3 Days - P50 PROMO");
                            } else {
                                return;
                            }
                            break;
                        case 2:
                            choice = 0;
                            System.out.println("|=================================|");
                            System.out.println(" *** 1GB / 7 Days - P105 PROMO ***");
                            System.out.println("|=================================|");
                            System.out.println("--> Get 1GB 4G data valid for 7 days");
                            System.out.println("[1] Subscribe");
                            System.out.println("[2] Exit");

                            System.out.print("Enter a choice: ");
                            choice = input.nextInt();
                            if (choice == 1) {
                                System.out.println("You are now subscribed to 1GB / 7 Days - P105 PROMO");
                            } else {
                                return;
                            }
                            break;
                        case 3:
                            choice = 0;
                            System.out.println("|=================================|");
                            System.out.println(" *** 1GB / 15 Days - P200 PROMO ***");
                            System.out.println("|=================================|");
                            System.out.println("--> Get 1GB 4G data valid for 15 days");
                            System.out.println("[1] Subscribe");
                            System.out.println("[2] Exit");

                            System.out.print("Enter a choice: ");
                            choice = input.nextInt();
                            if (choice == 1) {
                                System.out.println("You are now subscribed to 1GB / 15 Days - P200 PROMO");
                            } else {
                                return;
                            }
                            break;
                    }
                break;
            case 4:
                choice = 0;
                System.out.println("|=================================|");
                System.out.println("    *** MAGIC DATA PROMOS ***");
                System.out.println("|=================================|");

                System.out.println("[1] Magic Data 99");
                System.out.println("[2] Magic Data 149");
                System.out.println("[3] Magic Data 249");

                System.out.print("Enter a choice: ");
                choice = input.nextInt();

                    switch (choice) {
                        case 1:
                            choice = 0;
                            System.out.println("|=================================|");
                            System.out.println("   *** Magic Data 99 PROMO ***");
                            System.out.println("|=================================|");
                            System.out.println("--> Get 2GB non-expiring data");
                            System.out.println("[1] Subscribe");
                            System.out.println("[2] Exit");

                            System.out.print("Enter a choice: ");
                            choice = input.nextInt();
                            if (choice == 1) {
                                System.out.println("You are now subscribed to Magic Data 99 PROMO");
                            } else {
                                return;
                            }
                            break;
                        case 2:
                            choice = 0;
                            System.out.println("|=================================|");
                            System.out.println("   *** Magic Data 149 PROMO ***");
                            System.out.println("|=================================|");
                            System.out.println("--> Get 4GB non-expiring data");
                            System.out.println("[1] Subscribe");
                            System.out.println("[2] Exit");

                            System.out.print("Enter a choice: ");
                            choice = input.nextInt();
                            if (choice == 1) {
                                System.out.println("You are now subscribed to Magic Data 149 PROMO PROMO");
                            } else {
                                return;
                            }
                            break;
                        case 3:
                            choice = 0;
                            System.out.println("|=================================|");
                            System.out.println("   *** Magic Data 249 PROMO ***");
                            System.out.println("|=================================|");
                            System.out.println("--> Get 8GB non-expiring data");
                            System.out.println("[1] Subscribe");
                            System.out.println("[2] Exit");

                            System.out.print("Enter a choice: ");
                            choice = input.nextInt();
                            if (choice == 1) {
                                System.out.println("You are now subscribed to Magic Data 249 PROMO");
                            } else {
                                return;
                            }
                            break;
                    }

                break;
            case 5:
                choice = 0;
                System.out.println("|=================================|");
                System.out.println("    *** ALL DATA PROMOS ***");
                System.out.println("|=================================|");

                System.out.println("[1] All Data 50");
                System.out.println("[2] All Data 99");
                System.out.println("[3] All Data 299");

                System.out.print("Enter a choice: ");
                choice = input.nextInt();

                    switch (choice) {
                        case 1:
                            choice = 0;
                            System.out.println("|=================================|");
                            System.out.println("    *** All Data 50 PROMO ***");
                            System.out.println("|=================================|");
                            System.out.println("--> Get 2GB all-access data for 3 days");
                            System.out.println("[1] Subscribe");
                            System.out.println("[2] Exit");

                            System.out.print("Enter a choice: ");
                            choice = input.nextInt();
                            if (choice == 1) {
                                System.out.println("You are now subscribed to All Data 50 PROMO");
                            } else {
                                return;
                            }
                            break;
                        case 2:
                            choice = 0;
                            System.out.println("|=================================|");
                            System.out.println("    *** All Data 99 PROMO ***");
                            System.out.println("|=================================|");
                            System.out.println("--> Get 4GB all-access data for 7 days");
                            System.out.println("[1] Subscribe");
                            System.out.println("[2] Exit");

                            System.out.print("Enter a choice: ");
                            choice = input.nextInt();
                            if (choice == 1) {
                                System.out.println("You are now subscribed to All Data 99 PROMO");
                            } else {
                                return;
                            }
                            break;
                        case 3:
                            choice = 0;
                            System.out.println("|=================================|");
                            System.out.println("    *** All Data 299 PROMO ***");
                            System.out.println("|=================================|");
                            System.out.println("--> Get 16GB all-access data for 30 days");
                            System.out.println("[1] Subscribe");
                            System.out.println("[2] Exit");

                            System.out.print("Enter a choice: ");
                            choice = input.nextInt();
                            if (choice == 1) {
                                System.out.println("You are now subscribed to All Data 299 PROMO");
                            } else {
                                return;
                            }
                            break;
                        default:
                            System.out.println("Invalid!");
                    }
                break;
            default:
                System.out.println("Invalid!");
        }

    }
}
