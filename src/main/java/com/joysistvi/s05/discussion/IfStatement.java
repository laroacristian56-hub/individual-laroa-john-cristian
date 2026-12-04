package com.joysistvi.s05.discussion;

public class IfStatement {

    public static void main(String[] args) {
        String remark = "";
        int grade = 90;

        if (grade >= 90) { // 90-100
            remark = "A";
        } else if (grade >= 80) {   // 80-89
            remark = "B";
        } else if (grade >= 75) {   // 70-79
            remark = "C";
        } else {
            remark = "F";   // 75 below
        }

        System.out.println("Remark: " + remark);

        /*
        int x = -100;

        String result = "";
        if (x < 0) {
            result = "Negative";
        } else {
            result = "Positive";
        }



        System.out.println(result + " Number");
/*
        int num = 50, num2 = 51;
        int x = 0;

        if (num > num2) {
            x = num;
        } else {
            x = num2;
        }

        System.out.println(x);
        */
    }

}
