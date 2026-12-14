import java.util.Arrays;

/**
 * Problem: Search for a target integer in a sorted array using Binary Search.
 *
 * Approach:
 * - Maintain `left` and `right` bounds.
 * - Compute `mid = left + (right - left) / 2` to prevent integer overflow.
 * - Return the index if found, or -1 if absent or the array is null/empty.
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */
public class BinarySearch {

    public static int binarySearch(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return -1;
        }

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {-10, -3, 0, 5, 9, 12, 20};
        int[] targets = {9, -10, 20, 7};

        System.out.println("=== Binary Search ===");
        System.out.println("Sorted Array: " + Arrays.toString(nums));
        for (int target : targets) {
            System.out.println("Target: " + target + " -> Index: " + binarySearch(nums, target));
        }
        System.out.println("Empty Array, Target: 5 -> Index: " + binarySearch(new int[0], 5));
    }
}
