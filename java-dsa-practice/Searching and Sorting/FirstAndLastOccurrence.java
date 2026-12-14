import java.util.Arrays;

/**
 * Problem: Find the first and last position (0-based indices) of a target value
 * in a sorted integer array. Return [-1, -1] if the target is not found.
 *
 * Approach:
 * - Run two modified binary searches:
 *   1) Find the leftmost (first) occurrence by continuing left on match.
 *   2) Find the rightmost (last) occurrence by continuing right on match.
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */
public class FirstAndLastOccurrence {

    private static int findBound(int[] nums, int target, boolean findFirst) {
        int left = 0;
        int right = nums.length - 1;
        int result = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                result = mid;
                if (findFirst) {
                    right = mid - 1; // Keep searching left half
                } else {
                    left = mid + 1;  // Keep searching right half
                }
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return result;
    }

    public static int[] searchRange(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return new int[]{-1, -1};
        }
        int first = findBound(nums, target, true);
        if (first == -1) {
            return new int[]{-1, -1};
        }
        int last = findBound(nums, target, false);
        return new int[]{first, last};
    }

    public static void main(String[] args) {
        int[] nums = {5, 7, 7, 8, 8, 8, 10};
        int[] targets = {8, 7, 5, 6};

        System.out.println("=== First and Last Occurrence ===");
        System.out.println("Sorted Array: " + Arrays.toString(nums));
        for (int target : targets) {
            System.out.println("Target: " + target + " -> Range: " + Arrays.toString(searchRange(nums, target)));
        }
    }
}
