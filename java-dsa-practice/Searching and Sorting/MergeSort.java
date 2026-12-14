import java.util.Arrays;

/**
 * Problem: Sort an integer array in ascending order using Merge Sort.
 *
 * Approach:
 * - Divide the array recursively into two halves until subarrays of size 1 are reached.
 * - Merge the two sorted halves back together into the original array.
 *
 * Time Complexity: O(n log n) in best, average, and worst cases
 * Space Complexity: O(n) for temporary merge arrays
 */
public class MergeSort {

    public static void mergeSort(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return;
        }
        sort(nums, 0, nums.length - 1);
    }

    private static void sort(int[] nums, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        sort(nums, left, mid);
        sort(nums, mid + 1, right);
        merge(nums, left, mid, right);
    }

    private static void merge(int[] nums, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] leftArr = new int[n1];
        int[] rightArr = new int[n2];

        System.arraycopy(nums, left, leftArr, 0, n1);
        System.arraycopy(nums, mid + 1, rightArr, 0, n2);

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (leftArr[i] <= rightArr[j]) {
                nums[k++] = leftArr[i++];
            } else {
                nums[k++] = rightArr[j++];
            }
        }

        while (i < n1) {
            nums[k++] = leftArr[i++];
        }
        while (j < n2) {
            nums[k++] = rightArr[j++];
        }
    }

    public static void main(String[] args) {
        int[][] testCases = {
            {38, 27, 43, 3, 9, 82, 10},
            {5, -1, 3, 0, -4},
            {42},
            {}
        };

        System.out.println("=== Merge Sort ===");
        for (int[] arr : testCases) {
            int[] copy = Arrays.copyOf(arr, arr.length);
            mergeSort(copy);
            System.out.println("Input: " + Arrays.toString(arr) + " -> Sorted: " + Arrays.toString(copy));
        }
    }
}
