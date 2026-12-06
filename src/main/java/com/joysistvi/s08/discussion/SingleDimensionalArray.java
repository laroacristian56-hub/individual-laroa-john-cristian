package com.joysistvi.s08.discussion;
import java.util.Scanner;

public class SingleDimensionalArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] cars  = {"Sedan", "SUV", "EV", "Pickup", "Van"};

        for (int i = 0; i < cars.length; i++) {
            System.out.println(cars[i]);
        }

        int[] numbers = new int[5];

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number #" + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        for (int number : numbers) {
            System.out.println(number);
        }

    }
}
