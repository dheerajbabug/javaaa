/**
 * Problem: Determine whether two strings are anagrams of each other.
 *
 * Approach:
 * - If either string is null or lengths differ, return false.
 * - Use a fixed-size character frequency array (for extended ASCII 256 characters)
 *   incrementing for s and decrementing for t.
 * - Verify all counts return to zero.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1) (fixed array of size 256)
 */
public class ValidAnagram {

    public static boolean isAnagram(String s, String t) {
        if (s == null || t == null || s.length() != t.length()) {
            return false;
        }

        int[] freq = new int[256];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
            freq[t.charAt(i)]--;
        }

        for (int count : freq) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String[][] testCases = {
            {"anagram", "nagaram"},
            {"rat", "car"},
            {"listen", "silent"},
            {"", ""},
            {"abc", "ab"}
        };

        System.out.println("=== Valid Anagram ===");
        for (String[] pair : testCases) {
            System.out.println("Input: (\"" + pair[0] + "\", \"" + pair[1] + "\") -> isAnagram: "
                    + isAnagram(pair[0], pair[1]));
        }
    }
}
