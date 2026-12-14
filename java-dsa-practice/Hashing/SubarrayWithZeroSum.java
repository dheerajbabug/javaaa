import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Problem: Check whether an integer array contains at least one contiguous subarray
 * whose elements sum to 0.
 *
 * Approach:
 * - Maintain a running prefix sum and store seen prefix sums in a HashSet.
 * - A zero-sum subarray exists if:
 *   1) Any element itself is 0, OR
 *   2) The running prefix sum becomes 0, OR
 *   3) The current prefix sum was already seen earlier.
 *
 * Time Complexity: O(n) average
 * Space Complexity: O(n)
 */
public class SubarrayWithZeroSum {

    public static boolean hasZeroSumSubarray(int[] nums) {
        if (nums == null || nums.length == 0) {
            return false;
        }

        Set<Long> seenPrefixSums = new HashSet<>();
        long prefixSum = 0;

        for (int num : nums) {
            prefixSum += num;
            if (prefixSum == 0 || seenPrefixSums.contains(prefixSum)) {
                return true;
            }
            seenPrefixSums.add(prefixSum);
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] testCases = {
            {4, 2, -3, 1, 6},
            {4, 2, 0, 1, 6},
            {-3, 2, 3, 1, 6},
            {1, -1},
            {}
        };

        System.out.println("=== Subarray with Zero Sum ===");
        for (int[] arr : testCases) {
            System.out.println("Input: " + Arrays.toString(arr) + " -> hasZeroSumSubarray: "
                    + hasZeroSumSubarray(arr));
        }
    }
}
