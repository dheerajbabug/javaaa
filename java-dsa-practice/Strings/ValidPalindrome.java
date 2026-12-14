/**
 * Problem: Check whether a string is a palindrome considering only alphanumeric characters
 * and ignoring case.
 *
 * Approach:
 * - Use two pointers (left and right) moving inward.
 * - Skip non-alphanumeric characters using Character.isLetterOrDigit().
 * - Compare characters after converting to lowercase.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
public class ValidPalindrome {

    public static boolean isPalindrome(String s) {
        if (s == null) {
            return false;
        }

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {
        String[] testCases = {
            "A man, a plan, a canal: Panama",
            "race a car",
            " ",
            "Madam",
            "0P"
        };

        System.out.println("=== Valid Palindrome ===");
        for (String s : testCases) {
            System.out.println("Input: \"" + s + "\" -> isPalindrome: " + isPalindrome(s));
        }
    }
}
