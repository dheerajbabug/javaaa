import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Problem: Given an integer array and a target sum, return indices of two distinct elements
 * that add up to the target.
 *
 * Approach:
 * - Use a HashMap to store (value -> index) for elements seen so far.
 * - For each element, check if (target - nums[i]) already exists in the map.
 * - Returns an empty array if no valid pair exists or input is invalid.
 *
 * Time Complexity: O(n) average
 * Space Complexity: O(n)
 */
public class TwoSum {

    public static int[] findTwoSum(int[] nums, int target) {
        if (nums == null || nums.length < 2) {
            return new int[0];
        }

        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (seen.containsKey(complement)) {
                return new int[]{seen.get(complement), i};
            }
            seen.put(nums[i], i);
        }
        return new int[0];
    }

    public static void main(String[] args) {
        System.out.println("=== Two Sum ===");
        int[] nums1 = {2, 7, 11, 15};
        System.out.println("Input: " + Arrays.toString(nums1) + ", target=9 -> "
                + Arrays.toString(findTwoSum(nums1, 9)));

        int[] nums2 = {3, 2, 4};
        System.out.println("Input: " + Arrays.toString(nums2) + ", target=6 -> "
                + Arrays.toString(findTwoSum(nums2, 6)));

        int[] nums3 = {3, 3};
        System.out.println("Input: " + Arrays.toString(nums3) + ", target=6 -> "
                + Arrays.toString(findTwoSum(nums3, 6)));

        int[] nums4 = {1, 2, 3};
        System.out.println("Input: " + Arrays.toString(nums4) + ", target=10 -> "
                + Arrays.toString(findTwoSum(nums4, 10)));
    }
}
