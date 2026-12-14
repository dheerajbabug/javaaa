/**
 * Problem: Check whether a given integer is a prime number.
 *
 * Approach:
 * - Numbers <= 1 are not prime.
 * - 2 and 3 are prime.
 * - Any number divisible by 2 or 3 is not prime.
 * - Check remaining divisors of the form 6k - 1 and 6k + 1 up to sqrt(n).
 *
 * Time Complexity: O(sqrt(n))
 * Space Complexity: O(1)
 */
public class CheckPrimeNumber {

    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        if (n <= 3) {
            return true;
        }
        if (n % 2 == 0 || n % 3 == 0) {
            return false;
        }

        // All primes greater than 3 are of the form 6k +/- 1
        for (int i = 5; (long) i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] testCases = {-5, 0, 1, 2, 17, 25, 97, 100};

        System.out.println("=== Prime Number Check ===");
        for (int num : testCases) {
            System.out.println("Input: " + num + " -> isPrime: " + isPrime(num));
        }
    }
}
