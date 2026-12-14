/**
 * Problem: Check whether a given non-negative integer is an Armstrong (narcissistic) number.
 * Definition: A k-digit number is an Armstrong number if the sum of its digits
 * each raised to the power k equals the number itself (e.g., 153 = 1^3 + 5^3 + 3^3).
 *
 * Approach:
 * - Negative numbers are not considered Armstrong numbers.
 * - Count the number of digits k (0 has 1 digit and 0^1 = 0).
 * - Sum digit^k using integer exponentiation to avoid floating-point precision issues.
 *
 * Time Complexity: O(d^2) where d is the number of digits (d = O(log10(n)))
 * Space Complexity: O(1)
 */
public class ArmstrongNumber {

    private static long intPow(int base, int exp) {
        long result = 1;
        for (int i = 0; i < exp; i++) {
            result *= base;
        }
        return result;
    }

    public static boolean isArmstrong(int n) {
        if (n < 0) {
            return false;
        }
        if (n == 0) {
            return true;
        }

        int digits = 0;
        int temp = n;
        while (temp > 0) {
            digits++;
            temp /= 10;
        }

        long sum = 0;
        temp = n;
        while (temp > 0) {
            int digit = temp % 10;
            sum += intPow(digit, digits);
            temp /= 10;
        }

        return sum == n;
    }

    public static void main(String[] args) {
        int[] testCases = {-153, 0, 5, 153, 370, 371, 407, 1634, 123};

        System.out.println("=== Armstrong Number Check ===");
        for (int num : testCases) {
            System.out.println("Input: " + num + " -> isArmstrong: " + isArmstrong(num));
        }
    }
}
