
package com.joysistvi.s10.activity;

import java.util.Arrays;

public class StringMethods_Activity {

    public static void main(String[] args) {

        String message = "Learning Java Programming";

        System.out.println("Original String: " + message);

        boolean hasJava = message.contains("Java");
        System.out.println("contains(): " + hasJava);

        boolean hasEnding = message.endsWith("Programming");
        System.out.println("endsWith(): " + hasEnding);

        boolean hasBeginning = message.startsWith("Learning");
        System.out.println("startsWith(): " + hasBeginning);

        int position = message.indexOf("Programming");
        System.out.println("indexOf(): " + position);

        String spacedText = "   Welcome to Java!   ";
        String cleanedText = spacedText.trim();
        System.out.println("trim(): " + cleanedText);

        String updatedMessage = message.replace("Java", "Python");
        System.out.println("replace(): " + updatedMessage);

        char[] letters = "JAVA".toCharArray();
        System.out.println("toCharArray(): " + Arrays.toString(letters));

        double price = 199.99;
        String convertedPrice = String.valueOf(price);
        System.out.println("valueOf(): " + convertedPrice);

    }
}
