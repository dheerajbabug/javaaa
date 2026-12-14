import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem: Determine if a string containing '(', ')', '{', '}', '[', ']' has valid,
 * properly nested brackets.
 *
 * Approach:
 * - Use an ArrayDeque as a stack.
 * - Push the expected closing bracket whenever an opening bracket is encountered.
 * - On a closing bracket, verify the stack is non-empty and matches the top expected bracket.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */
public class ValidParentheses {

    public static boolean isValid(String s) {
        if (s == null) {
            return false;
        }
        if (s.length() % 2 != 0) {
            return false;
        }

        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '(') {
                stack.push(')');
            } else if (ch == '{') {
                stack.push('}');
            } else if (ch == '[') {
                stack.push(']');
            } else if (stack.isEmpty() || stack.pop() != ch) {
                return false;
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        String[] testCases = {"()", "()[]{}", "(]", "([)]", "{[]}", "", "("};

        System.out.println("=== Valid Parentheses ===");
        for (String s : testCases) {
            System.out.println("Input: \"" + s + "\" -> isValid: " + isValid(s));
        }
    }
}
