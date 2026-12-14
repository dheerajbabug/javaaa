import java.util.Arrays;

/**
 * Problem: Find the longest common prefix string amongst an array of strings.
 *
 * Approach:
 * - Return "" if array is null or empty.
 * - Start with the first string as the candidate prefix.
 * - Shrink the prefix until it matches the start of each subsequent string.
 *
 * Time Complexity: O(S) where S is the sum of characters across all strings
 * Space Complexity: O(1) auxiliary space
 */
public class LongestCommonPrefix {

    public static String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0 || strs[0] == null) {
            return "";
        }

        String prefix = strs[0];
        for (int i = 1; i < strs.length; i++) {
            if (strs[i] == null) {
                return "";
            }
            while (!strs[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);
                if (prefix.isEmpty()) {
                    return "";
                }
            }
        }
        return prefix;
    }

    public static void main(String[] args) {
        String[][] testCases = {
            {"flower", "flow", "flight"},
            {"dog", "racecar", "car"},
            {"interview", "internet", "internal"},
            {""},
            {}
        };

        System.out.println("=== Longest Common Prefix ===");
        for (String[] arr : testCases) {
            System.out.println("Input: " + Arrays.toString(arr) + " -> LCP: \"" + longestCommonPrefix(arr) + "\"");
        }
    }
}
