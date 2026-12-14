import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Problem: Find the first non-repeating character in a string and return its index
 * (or -1 if every character repeats or the string is empty).
 *
 * Approach:
 * - Count character frequencies using a LinkedHashMap to preserve insertion order.
 * - Iterate over the string (or map) to return the index of the first character with count 1.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(k) where k is the number of distinct characters
 */
public class FirstNonRepeatingCharacter {

    public static int firstUniqueCharIndex(String s) {
        if (s == null || s.isEmpty()) {
            return -1;
        }

        Map<Character, Integer> counts = new LinkedHashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            counts.put(ch, counts.getOrDefault(ch, 0) + 1);
        }

        for (int i = 0; i < s.length(); i++) {
            if (counts.get(s.charAt(i)) == 1) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        String[] testCases = {"leetcode", "loveleetcode", "aabb", "", "swiss"};

        System.out.println("=== First Non-Repeating Character ===");
        for (String s : testCases) {
            int idx = firstUniqueCharIndex(s);
            String desc = (idx == -1) ? "none (-1)" : "'" + s.charAt(idx) + "' at index " + idx;
            System.out.println("Input: \"" + s + "\" -> " + desc);
        }
    }
}
