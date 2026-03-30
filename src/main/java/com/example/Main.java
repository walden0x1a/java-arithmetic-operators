package com.example;

public class Main {

    public static void main(String[] args) {

        // -----------------------------------------------
        // 3.1 Addition
        // -----------------------------------------------
        System.out.println("=== 3.1 Addition ===");

        int sum = 7 + 5;
        double total = 2.5 + 1.5;

        System.out.println("int sum = 7 + 5:          " + sum);
        System.out.println("double total = 2.5 + 1.5: " + total);

        String text = "Tech" + "Corp";
        System.out.println("String + String:          " + text);

        // -----------------------------------------------
        // 3.2 Subtraction
        // -----------------------------------------------
        System.out.println("\n=== 3.2 Subtraction ===");

        int difference = 10 - 4;
        double balance = 100.0 - 35.5;

        System.out.println("int difference = 10 - 4:       " + difference);
        System.out.println("double balance = 100.0 - 35.5: " + balance);

        // -----------------------------------------------
        // 3.3 Multiplication
        // -----------------------------------------------
        System.out.println("\n=== 3.3 Multiplication ===");

        int product = 3 * 4;
        double scaled = 2.5 * 3;

        System.out.println("int product = 3 * 4:     " + product);
        System.out.println("double scaled = 2.5 * 3: " + scaled);

        // -----------------------------------------------
        // 3.4 Division
        // -----------------------------------------------
        System.out.println("\n=== 3.4 Division ===");

        int result1 = 7 / 2;
        double result2 = 7.0 / 2;

        System.out.println("int result1 = 7 / 2:      " + result1);  // 3
        System.out.println("double result2 = 7.0 / 2: " + result2);  // 3.5
        System.out.println("Same operator, different types = different results!");

        // -----------------------------------------------
        // 5.1 Increment
        // -----------------------------------------------
        System.out.println("\n=== 5.1 Increment ===");

        // Basic increment
        int x = 5;
        x++;
        System.out.println("x = 5, after x++: " + x);  // 6

        // Prefix vs postfix — the key difference
        int a = 5;
        int b = ++a;  // a increments FIRST, then b gets the value
        System.out.println("\nPrefix ++a:");
        System.out.println("a = " + a);  // 6
        System.out.println("b = " + b);  // 6 — b gets the already-incremented value

        int c = 5;
        int d = c++;  // d gets the value FIRST, then c increments
        System.out.println("\nPostfix c++:");
        System.out.println("c = " + c);  // 6
        System.out.println("d = " + d);  // 5 — d gets the original value

        System.out.println("\nKey difference:");
        System.out.println("++a → increment first, then use the value");
        System.out.println("c++ → use the value first, then increment");

        // -----------------------------------------------
        // 5.2 Decrement
        // -----------------------------------------------
        System.out.println("\n=== 5.2 Decrement ===");

        // Basic decrement
        int y = 5;
        y--;
        System.out.println("y = 5, after y--: " + y);  // 4

        // Prefix vs postfix — same logic as increment
        int e = 5;
        int f = --e;  // e decrements FIRST, then f gets the value
        System.out.println("\nPrefix --e:");
        System.out.println("e = " + e);  // 4
        System.out.println("f = " + f);  // 4

        int g = 5;
        int h = g--;  // h gets the value FIRST, then g decrements
        System.out.println("\nPostfix g--:");
        System.out.println("g = " + g);  // 4
        System.out.println("h = " + h);  // 5
    }
}
