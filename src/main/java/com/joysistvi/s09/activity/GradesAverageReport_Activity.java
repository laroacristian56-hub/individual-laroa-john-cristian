
package com.joysistvi.s09.activity;

import java.util.Scanner;

public class GradesAverageReport_Activity {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        System.out.print("Enter number of subjects: ");
        int numberOfSubjects = input.nextInt();

        input.nextLine();

        String[] subjects = new String[numberOfSubjects];
        String[] students = new String[numberOfStudents];

        double[][] grades = new double[numberOfStudents][numberOfSubjects];

        System.out.println("\nEnter subject names:");

        for (int i = 0; i < numberOfSubjects; i++) {

            System.out.print("Subject " + (i + 1) + ": ");
            subjects[i] = input.nextLine();

        }

        for (int i = 0; i < numberOfStudents; i++) {

            System.out.print("\nName of Student " + (i + 1) + ": ");
            students[i] = input.nextLine();

            System.out.println("Enter grades for each subject:");

            for (int j = 0; j < numberOfSubjects; j++) {

                System.out.print(subjects[j] + ": ");
                grades[i][j] = input.nextDouble();

            }

            input.nextLine();
        }


        System.out.println("\nGrades Report");
        System.out.printf("%-15s", "Student");

        for (int i = 0; i < numberOfSubjects; i++) {
            System.out.printf("%-15s", subjects[i]);
        }

        System.out.printf("%-10s%n", "Average");

        for (int i = 0; i < numberOfStudents; i++) {

            double total = 0;

            System.out.printf("%-15s", students[i]);

            for (int j = 0; j < numberOfSubjects; j++) {

                System.out.printf("%-15.2f", grades[i][j]);

                total += grades[i][j];

            }

            double average = total / numberOfSubjects;

            System.out.printf("%-10.2f%n", average);

        }

        input.close();

    }
}
