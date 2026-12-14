/**
 * Problem: Compute x raised to the power n (x^n) using recursive binary exponentiation.
 *
 * Approach:
 * - Use `long` for exponent so `Integer.MIN_VALUE` can be negated safely without overflow.
 * - Base case: x^0 = 1.0.
 * - If n < 0, compute (1 / x)^(-n).
 * - Divide exponent by 2 recursively: x^n = half * half (multiplied by x if n is odd).
 *
 * Time Complexity: O(log |n|)
 * Space Complexity: O(log |n|) due to recursion stack
 */
public class PowerCalculation {

    public static double power(double x, int n) {
        long exp = n;
        if (exp < 0) {
            if (x == 0.0) {
                throw new ArithmeticException("0 cannot be raised to a negative power.");
            }
            x = 1.0 / x;
            exp = -exp;
        }
        return fastPow(x, exp);
    }

    private static double fastPow(double x, long n) {
        if (n == 0) {
            return 1.0;
        }
        double half = fastPow(x, n / 2);
        return (n % 2 == 0) ? half * half : half * half * x;
    }

    public static void main(String[] args) {
        System.out.println("=== Power Calculation (Binary Exponentiation) ===");
        System.out.println("2.0 ^ 10 = " + power(2.0, 10));
        System.out.println("2.1 ^ 3 = " + String.format("%.3f", power(2.1, 3)));
        System.out.println("2.0 ^ -2 = " + power(2.0, -2));
        System.out.println("5.0 ^ 0 = " + power(5.0, 0));
    }
}
