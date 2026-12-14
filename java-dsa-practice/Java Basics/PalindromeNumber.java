/**
 * Problem: Check whether a given integer is a palindrome without converting it to a String.
 *
 * Approach:
 * - Negative numbers are not palindromes (e.g., -121 != 121-).
 * - Numbers ending in 0 (except 0 itself) cannot be palindromes.
 * - Reverse only the second half of the digits to avoid integer overflow.
 * - Compare the first half with the reversed second half (handling odd/even digit counts).
 *
 * Time Complexity: O(log10(n)) - proportional to number of digits
 * Space Complexity: O(1)
 */
public class PalindromeNumber {

    public static boolean isPalindrome(int x) {
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }

        int reversedHalf = 0;
        while (x > reversedHalf) {
            int digit = x % 10;
            reversedHalf = reversedHalf * 10 + digit;
            x /= 10;
        }

        // For odd digit count, middle digit is in reversedHalf / 10
        return x == reversedHalf || x == reversedHalf / 10;
    }

    public static void main(String[] args) {
        int[] testCases = {0, 7, 121, -121, 10, 1221, 12321, 12345};

        System.out.println("=== Palindrome Number Check ===");
        for (int num : testCases) {
            System.out.println("Input: " + num + " -> isPalindrome: " + isPalindrome(num));
        }
    }
}
