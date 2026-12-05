package com.joysistvi.s07.activity;

import java.util.Scanner;

public class MultiplicationTableScanner_Activity {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.printf("Enter number: ");
        int number = input.nextInt();

        System.out.println("Multiplication Table of " + number);

        for (int x = 1; x <= 10; x++) {
            System.out.println( number + " x " + x + " = " + (number * x));
        }

        input.close();
    }
}
