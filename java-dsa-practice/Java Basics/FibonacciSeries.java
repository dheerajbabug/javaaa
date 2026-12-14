import java.util.Arrays;

/**
 * Problem: Generate the first N terms of the Fibonacci series iteratively.
 *
 * Approach:
 * - Handle non-positive N cleanly by returning an empty array.
 * - Maintain two variables (prev and curr) and build the sequence iteratively.
 * - Use long to reduce the risk of overflow for larger N (up to N = 92).
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n) for storing the output sequence (O(1) auxiliary if printed directly)
 */
public class FibonacciSeries {

    public static long[] generateFibonacci(int n) {
        if (n <= 0) {
            return new long[0];
        }

        long[] series = new long[n];
        series[0] = 0;
        if (n == 1) {
            return series;
        }

        series[1] = 1;
        for (int i = 2; i < n; i++) {
            series[i] = series[i - 1] + series[i - 2];
        }
        return series;
    }

    public static void main(String[] args) {
        int[] testCounts = {0, 1, 2, 7, 10};

        System.out.println("=== Fibonacci Series ===");
        for (int n : testCounts) {
            System.out.println("N = " + n + " -> " + Arrays.toString(generateFibonacci(n)));
        }
    }
}
