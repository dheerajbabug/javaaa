import java.util.Arrays;

/**
 * Problem: Move all zeros in an array to the end while preserving the relative order
 * of all non-zero elements (in-place).
 *
 * Approach:
 * - Maintain an `insertPos` pointer for the next non-zero element.
 * - Traverse the array; whenever a non-zero element is found, swap it with `insertPos`
 *   and advance `insertPos`.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
public class MoveZerosToEnd {

    public static void moveZeros(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return;
        }

        int insertPos = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                if (i != insertPos) {
                    int temp = nums[insertPos];
                    nums[insertPos] = nums[i];
                    nums[i] = temp;
                }
                insertPos++;
            }
        }
    }

    public static void main(String[] args) {
        int[][] testCases = {
            {0, 1, 0, 3, 12},
            {0, 0, 0},
            {1, 2, 3},
            {},
            {4, 0, 5, 0, 0, 2}
        };

        System.out.println("=== Move Zeros to End ===");
        for (int[] arr : testCases) {
            int[] copy = Arrays.copyOf(arr, arr.length);
            moveZeros(copy);
            System.out.println("Input: " + Arrays.toString(arr) + " -> Output: " + Arrays.toString(copy));
        }
    }
}
