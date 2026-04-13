package org.example;

/**
 * HelloApp.java
 * UC3: Display "Hello" with Command-Line Argument
 * or Default Message
 */

public class HelloApp {

    public static void main(String[] args) {

        // Using ternary operator
        String name = (args.length > 0) ? args[0] : "World";

        // Display output
        System.out.println("Hello, " + name + "!");
    }
}git   }
}