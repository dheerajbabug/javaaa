import java.util.Arrays;

/**
 * Problem: Find the contiguous subarray with the largest sum (Kadane's Algorithm).
 *
 * Approach:
 * - Handle null or empty array by throwing IllegalArgumentException.
 * - Initialize `currentSum` and `maxSum` to the first element so arrays with all negative
 *   numbers are handled accurately.
 * - For each subsequent element, choose either to extend the current subarray or start fresh.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
public class MaximumSubarraySum {

    public static int maxSubarraySum(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("Input array must not be null or empty.");
        }

        int currentSum = nums[0];
        int maxSum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;
    }

    public static void main(String[] args) {
        int[][] testCases = {
            {-2, 1, -3, 4, -1, 2, 1, -5, 4},
            {1},
            {5, 4, -1, 7, 8},
            {-8, -3, -6, -2, -5, -4}
        };

        System.out.println("=== Maximum Subarray Sum (Kadane's Algorithm) ===");
        for (int[] arr : testCases) {
            System.out.println("Input: " + Arrays.toString(arr) + " -> Max Sum: " + maxSubarraySum(arr));
        }
    }
}
