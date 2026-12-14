/**
 * Problem: Reverse the order of words in a given string, removing leading/trailing
 * spaces and collapsing multiple spaces between words into a single space.
 *
 * Approach:
 * - Handle null or blank strings.
 * - Scan from the end of the string to extract words and append them to a StringBuilder.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */
public class ReverseWordsInString {

    public static String reverseWords(String s) {
        if (s == null || s.trim().isEmpty()) {
            return "";
        }

        StringBuilder result = new StringBuilder();
        int i = s.length() - 1;

        while (i >= 0) {
            // Skip trailing/extra spaces
            while (i >= 0 && s.charAt(i) == ' ') {
                i--;
            }
            if (i < 0) {
                break;
            }

            int end = i;
            while (i >= 0 && s.charAt(i) != ' ') {
                i--;
            }

            if (result.length() > 0) {
                result.append(' ');
            }
            result.append(s, i + 1, end + 1);
        }

        return result.toString();
    }

    public static void main(String[] args) {
        String[] testCases = {
            "the sky is blue",
            "  hello world  ",
            "a good   example",
            "   ",
            "Java"
        };

        System.out.println("=== Reverse Words in a String ===");
        for (String input : testCases) {
            System.out.println("Input: \"" + input + "\" -> Output: \"" + reverseWords(input) + "\"");
        }
    }
}
