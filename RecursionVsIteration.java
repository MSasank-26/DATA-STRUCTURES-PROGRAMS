/*
Question:
Write a Program to illustrate the difference between recursion
and iteration by giving its time complexities.
*/

import java.util.Scanner;

public class RecursionVsIteration {

    // Recursive factorial
    static int recursiveFactorial(int n) {
        if (n == 0 || n == 1)
            return 1;
        return n * recursiveFactorial(n - 1);
    }

    // Iterative factorial
    static int iterativeFactorial(int n) {
        int fact = 1;

        for (int i = 1; i <= n; i++) {
            fact *= i;
        }

        return fact;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        System.out.println("Recursive Factorial: " + recursiveFactorial(n));
        System.out.println("Iterative Factorial: " + iterativeFactorial(n));

        /*
        Recursive Method:
        Time Complexity: O(n)
        Space Complexity: O(n)

        Iterative Method:
        Time Complexity: O(n)
        Space Complexity: O(1)

        Difference:
        - Recursion uses function calls.
        - Iteration uses loops.
        - Recursion consumes more memory.
        - Iteration is more memory efficient.
        */

        sc.close();
    }
}
