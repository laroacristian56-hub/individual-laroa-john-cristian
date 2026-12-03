package com.joysistvi.s02.activity;

public class DataType_Activity {

    public static void main(String[] args) {
        boolean isEnrolled = true;
        short yearLevel = 3;
        byte age = 22;
        int studentCount = 2450;
        long worldPopulation = 5900000000L;
        float temp = 46.5F;
        double height = 67.8923;
        String name = "John Cristian B. Laroa";
        char section = 'B';

        System.out.println("**=============================================**");
        System.out.println("           JAVA DATA TYPES ACTIVITY");
        System.out.println("**=============================================**");
        System.out.println("Student Name (String)   =>" + " " + name);
        System.out.println("---------------------------------------------");
        System.out.println("Section (char)          =>" + " " + section);
        System.out.println("---------------------------------------------");
        System.out.println("Student Age (byte)      =>" + " " + age);
        System.out.println("---------------------------------------------");
        System.out.println("Year Level (short)      =>" + " " + yearLevel);
        System.out.println("---------------------------------------------");
        System.out.println("Student Count (int)     =>" + " " + studentCount);
        System.out.println("---------------------------------------------");
        System.out.println("World Population (long) =>" + " " + worldPopulation);
        System.out.println("---------------------------------------------");
        System.out.println("Temperature (float)     =>" + " " + temp + "°C");
        System.out.println("---------------------------------------------");
        System.out.println("Height (double)         =>" + " " + height);
        System.out.println("---------------------------------------------");
        System.out.println("Is Enrolled (boolean)   =>" + " " + isEnrolled);
        System.out.println("**=============================================**");
    }

}
