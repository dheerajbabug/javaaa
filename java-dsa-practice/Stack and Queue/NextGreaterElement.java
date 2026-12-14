import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * Problem: For each element in an array, find the next greater element to its right.
 * If no greater element exists, assign -1.
 *
 * Approach:
 * - Traverse the array from right to left using a monotonic decreasing stack.
 * - Pop elements smaller than or equal to the current element because they cannot be
 *   the next greater element for current or any element further left.
 *
 * Time Complexity: O(n) - each element is pushed and popped at most once
 * Space Complexity: O(n)
 */
public class NextGreaterElement {

    public static int[] nextGreaterRight(int[] nums) {
        if (nums == null || nums.length == 0) {
            return new int[0];
        }

        int n = nums.length;
        int[] result = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek() <= nums[i]) {
                stack.pop();
            }
            result[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(nums[i]);
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] testCases = {
            {4, 5, 2, 25},
            {13, 7, 6, 12},
            {1, 2, 3, 4},
            {}
        };

        System.out.println("=== Next Greater Element ===");
        for (int[] arr : testCases) {
            System.out.println("Input: " + Arrays.toString(arr) + " -> NGE: " + Arrays.toString(nextGreaterRight(arr)));
        }
    }
}
