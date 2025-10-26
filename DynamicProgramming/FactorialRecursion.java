// Problem Statement: Compute factorial of a number using recursion
// Time Complexity: O(N)
// Space Complexity: O(N) due to recursion stack

import java.util.Scanner;

public class FactorialRecursion {
    static int factorial(int n) {
        if (n == 0 || n == 1) return 1;
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.println("Factorial of " + n + " = " + factorial(n));
        sc.close();
    }
}
