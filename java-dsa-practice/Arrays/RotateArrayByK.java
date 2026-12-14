import java.util.Arrays;

/**
 * Problem: Rotate an array to the right by k steps in-place.
 *
 * Approach:
 * - Normalize k using k = k % n (and handle negative k if passed).
 * - Reverse the entire array, reverse the first k elements, then reverse the remaining n - k elements.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
public class RotateArrayByK {

    private static void reverse(int[] nums, int left, int right) {
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }

    public static void rotateRight(int[] nums, int k) {
        if (nums == null || nums.length <= 1) {
            return;
        }

        int n = nums.length;
        k = ((k % n) + n) % n; // Normalize k even if k >= n or negative
        if (k == 0) {
            return;
        }

        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5, 6, 7};
        int[] arr2 = {-1, -100, 3, 99};
        int[] arr3 = {10};

        System.out.println("=== Rotate Array Right by K ===");
        System.out.print("Input: " + Arrays.toString(arr1) + ", k=3 -> ");
        rotateRight(arr1, 3);
        System.out.println(Arrays.toString(arr1));

        System.out.print("Input: " + Arrays.toString(arr2) + ", k=6 -> ");
        rotateRight(arr2, 6);
        System.out.println(Arrays.toString(arr2));

        System.out.print("Input: " + Arrays.toString(arr3) + ", k=4 -> ");
        rotateRight(arr3, 4);
        System.out.println(Arrays.toString(arr3));
    }
}
