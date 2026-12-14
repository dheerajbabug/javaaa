import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Problem: Count the frequency of each distinct element in an integer array.
 *
 * Approach:
 * - Traverse the array and record counts in a LinkedHashMap to preserve first-appearance order.
 * - Handle null or empty arrays gracefully by returning an empty map.
 *
 * Time Complexity: O(n) average
 * Space Complexity: O(k) where k is the number of distinct elements
 */
public class FrequencyCounter {

    public static Map<Integer, Integer> countFrequencies(int[] nums) {
        Map<Integer, Integer> freqMap = new LinkedHashMap<>();
        if (nums == null || nums.length == 0) {
            return freqMap;
        }

        for (int num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }
        return freqMap;
    }

    public static void main(String[] args) {
        int[][] testCases = {
            {10, 20, 20, 10, 10, 20, 5, 20},
            {1, 2, 3, 4},
            {}
        };

        System.out.println("=== Element Frequency Counter ===");
        for (int[] arr : testCases) {
            System.out.println("Input: " + Arrays.toString(arr) + " -> Frequencies: " + countFrequencies(arr));
        }
    }
}
