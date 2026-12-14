import java.util.Arrays;

/**
 * Problem: Find the second largest distinct element in an integer array.
 *
 * Approach:
 * - Handle null arrays or arrays with fewer than 2 elements.
 * - Track `largest` and `secondLargest` in a single pass using Integer objects (or sentinel flags)
 *   so Integer.MIN_VALUE in the array is handled accurately.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
public class SecondLargestElement {

    public static Integer findSecondLargest(int[] nums) {
        if (nums == null || nums.length < 2) {
            return null;
        }

        Integer largest = null;
        Integer secondLargest = null;

        for (int num : nums) {
            if (largest == null || num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num < largest && (secondLargest == null || num > secondLargest)) {
                secondLargest = num;
            }
        }
        return secondLargest;
    }

    public static void main(String[] args) {
        int[][] testCases = {
            {12, 35, 1, 10, 34, 1},
            {10, 10, 10},
            {5},
            {-10, -3, -20, -3},
            {Integer.MIN_VALUE, 0}
        };

        System.out.println("=== Second Largest Element ===");
        for (int[] arr : testCases) {
            System.out.println("Input: " + Arrays.toString(arr) + " -> Second Largest: " + findSecondLargest(arr));
        }
    }
}
