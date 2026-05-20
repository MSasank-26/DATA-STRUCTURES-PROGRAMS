/*
Question:
Write a Program to find the factorial of a given number using recursion
and analyze the time complexity.
*/

import java.util.Scanner;

public class FactorialUsingRecursion {

    // Recursive method to find factorial
    static int factorial(int n) {
        if (n == 0 || n == 1)
            return 1;
        else
            return n * factorial(n - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int result = factorial(num);

        System.out.println("Factorial of " + num + " = " + result);

        /*
        Time Complexity: O(n)
        Space Complexity: O(n)
        */

        sc.close();
    }
}
