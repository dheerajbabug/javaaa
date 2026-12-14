import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Problem: Generate all possible subsets (the power set) of an array of distinct integers.
 *
 * Approach:
 * - Use backtracking recursion: at each index, branch on either including or excluding the element,
 *   recording the current subset at every recursive call.
 *
 * Time Complexity: O(n * 2^n)
 * Space Complexity: O(n) auxiliary recursion stack (O(n * 2^n) including output list)
 */
public class GenerateSubsets {

    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null) {
            return result;
        }
        backtrack(nums, 0, new ArrayList<>(), result);
        return result;
    }

    private static void backtrack(int[] nums, int start, List<Integer> current, List<List<Integer>> result) {
        result.add(new ArrayList<>(current));

        for (int i = start; i < nums.length; i++) {
            current.add(nums[i]);
            backtrack(nums, i + 1, current, result);
            current.remove(current.size() - 1);
        }
    }

    public static void main(String[] args) {
        int[][] testCases = {
            {1, 2, 3},
            {0},
            {}
        };

        System.out.println("=== Generate All Subsets ===");
        for (int[] arr : testCases) {
            System.out.println("Input: " + Arrays.toString(arr) + " -> Subsets: " + subsets(arr));
        }
    }
}
