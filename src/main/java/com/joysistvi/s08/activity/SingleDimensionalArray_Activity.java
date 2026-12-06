package com.joysistvi.s08.activity;

import java.util.Scanner;

public class SingleDimensionalArray_Activity {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[5];
        int num = 0;
        double average = 0;
        int high = 0;

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
            num += numbers[i];
            if (numbers[i] > high) {
                high = numbers[i];
            }
        }

        int low = numbers[0];

        for (int i = 0; i <numbers.length; i++) {
            if (numbers[i] < low) {
                low = numbers[i];
            }
        }


        System.out.printf("\nNumbers entered: ");
        for (int number : numbers) {
            System.out.print(number + " ");

        }

        average = (double)num / numbers.length;

        System.out.printf("\nSum: %d", num);
        System.out.printf("\nAverage: %.1f \n", average);
        System.out.println("Highest number: " + high);
        System.out.println("Lowest number: " + low);

    }
}
