package org.example;

/**
 * HelloApp.java
 * UC3: Display "Hello" with Command-Line Argument or Default Message
 */

public class HelloApp {

    public static void main(String[] args) {

        // Default name
        String name = "World";

        // Check if argument is provided
        if (args.length > 0) {
            name = args[0];
        }

        // Display greeting
        System.out.println("Hello, " + name + "!");
    }
}