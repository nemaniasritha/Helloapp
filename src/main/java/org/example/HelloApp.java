package org.example;

/**
 * HelloApp.java
 * UC6: Display "Hello" with Multiple Command-Line Arguments
 * using substring to Remove Trailing Delimiter
 */

public class HelloApp {

    public static void main(String[] args) {

        // If no arguments provided
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {

            StringBuilder nameBuilder = new StringBuilder();

            // Enhanced for loop
            for (String name : args) {
                nameBuilder.append(name).append(", ");
            }

            // Remove last comma and space
            String names = nameBuilder.substring(0, nameBuilder.length() - 2);

            System.out.println("Hello, " + names + "!");
        }        }