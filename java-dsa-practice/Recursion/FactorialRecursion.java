/**
 * Problem: Compute the factorial of a non-negative integer n using recursion.
 *
 * Approach:
 * - Validate against negative input and values exceeding 20 (since 21! overflows 64-bit long).
 * - Base case: 0! = 1 and 1! = 1.
 * - Recursive step: n * factorial(n - 1).
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n) due to recursion call stack
 */
public class FactorialRecursion {

    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is undefined for negative numbers: " + n);
        }
        if (n > 20) {
            throw new IllegalArgumentException("Result overflows 64-bit long for n > 20: " + n);
        }
        if (n <= 1) {
            return 1L;
        }
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        int[] testCases = {0, 1, 5, 10, 20};

        System.out.println("=== Factorial Using Recursion ===");
        for (int n : testCases) {
            System.out.println(n + "! = " + factorial(n));
        }

        try {
            factorial(-3);
        } catch (IllegalArgumentException e) {
            System.out.println("Handled edge case (-3): " + e.getMessage());
        }
    }
}
