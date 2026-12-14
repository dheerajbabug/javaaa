import java.util.Arrays;

/**
 * Problem: Search for a target value in a sorted integer array using Recursive Binary Search.
 *
 * Approach:
 * - Base case: `left > right` means target is not present (return -1).
 * - Compute `mid` safely, compare `nums[mid]` with target, and recurse on the appropriate half.
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(log n) due to recursion call stack
 */
public class BinarySearchRecursive {

    public static int search(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return -1;
        }
        return searchHelper(nums, target, 0, nums.length - 1);
    }

    private static int searchHelper(int[] nums, int target, int left, int right) {
        if (left > right) {
            return -1;
        }

        int mid = left + (right - left) / 2;
        if (nums[mid] == target) {
            return mid;
        } else if (nums[mid] < target) {
            return searchHelper(nums, target, mid + 1, right);
        } else {
            return searchHelper(nums, target, left, mid - 1);
        }
    }

    public static void main(String[] args) {
        int[] nums = {2, 5, 8, 12, 16, 23, 38, 56};
        int[] targets = {23, 2, 56, 15};

        System.out.println("=== Recursive Binary Search ===");
        System.out.println("Sorted Array: " + Arrays.toString(nums));
        for (int target : targets) {
            System.out.println("Target: " + target + " -> Index: " + search(nums, target));
        }
        System.out.println("Null Array, Target: 5 -> Index: " + search(null, 5));
    }
}
