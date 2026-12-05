package com.joysistvi.s07.activity;

public class MultiplicationTablesNested_Activity {
    public static void main(String[] args) {

        for (int table = 1; table <= 10; table++) {
            System.out.println("Multiplication Table of " + table);
            for (int mult = 1; mult <= 10; mult++) {
                System.out.println(table + " x " + mult + " = " + (table * mult));
            }
        }
    }
}
