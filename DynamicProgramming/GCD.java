// Problem Statement: Find GCD of two numbers
// Time Complexity: O(log(min(a,b)))
// Space Complexity: O(1)

import java.util.Scanner;

public class GCD {
    static int gcd(int a, int b) {
        if(b == 0) return a;
        return gcd(b, a % b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("GCD of " + a + " and " + b + " = " + gcd(a, b));
        sc.close();
    }
}
