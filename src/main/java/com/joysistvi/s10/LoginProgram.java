package com.joysistvi.s10;
import java.util.Scanner;

public class LoginProgram {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String registeredEmail = "cristianlaroa9@gmail.com";
        String registeredPassword = "cris2004";
        int attempts = 1;

        do {
            System.out.println("=== LOGIN ===");
            System.out.println("Enter email: ");
            String email = scanner.nextLine();
            System.out.println("Enter password");
            String password = scanner.nextLine();
            if (email.equals(registeredEmail) && password.equals(registeredPassword)) {
                System.out.println("LOGIN SUCCESFUL. WELCOME CODEGO");
                return;
            }else {
                System.out.printf("INVALID EMAIL OR PASSWORD! PLEASE TRY AGAIN" + " " + "\nAttempts: " + attempts + "/3\n");
                attempts++;
            }
        } while(attempts <= 3);

        System.out.println("Maximum attempts reached! program will now be terminated");

    }
}
