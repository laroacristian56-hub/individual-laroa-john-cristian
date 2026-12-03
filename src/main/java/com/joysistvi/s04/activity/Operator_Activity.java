package com.joysistvi.s04.activity;

public class Operator_Activity {

    public static void main(String[] args) {
        int age = 18;
        boolean hasValidID = false;

        boolean isWeekend = false;
        boolean isHoliday = true;

        int score = 80;

        int num = 40;
        int num2 = 30;

        System.out.println("=========================================");
        System.out.println("  LOGICAL & TERNARY OPERATORS ACTIVITY");
        System.out.println("=========================================");
        System.out.println("Allowed to enter event :" + ((age >= 18) && hasValidID));
        System.out.println("No classes today       :" + (isWeekend || isHoliday));
        System.out.println("Exam Result            :" + ((score >= 75) ? "Passed" : "Failed"));
        System.out.println("Larger Number          :" + ((num > num2) ? num : num2));
        System.out.println("=========================================");

    }
}
