import java.util.Arrays;

/**
 * Problem: Sort an integer array in ascending order using Optimized Bubble Sort.
 *
 * Approach:
 * - Repeatedly step through the array, comparing adjacent elements and swapping if out of order.
 * - Use a `swapped` flag to exit early if a full pass completes without any swaps (already sorted).
 *
 * Time Complexity: O(n^2) worst/average, O(n) best case (already sorted)
 * Space Complexity: O(1)
 */
public class BubbleSort {

    public static void bubbleSort(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return;
        }

        int n = nums.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (nums[j] > nums[j + 1]) {
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }

    public static void main(String[] args) {
        int[][] testCases = {
            {64, 34, 25, 12, 22, 11, 90},
            {1, 2, 3, 4, 5},
            {5, 1, 4, 2, 8},
            {}
        };

        System.out.println("=== Bubble Sort ===");
        for (int[] arr : testCases) {
            int[] copy = Arrays.copyOf(arr, arr.length);
            bubbleSort(copy);
            System.out.println("Input: " + Arrays.toString(arr) + " -> Sorted: " + Arrays.toString(copy));
        }
    }
}
