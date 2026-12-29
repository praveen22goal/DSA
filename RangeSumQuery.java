
import java.util.*;

public class Main {

    // Input
    static int[] numbers = {-3, 6, 2, 4, 5, 2, 8, -9, 3, 1};

    static int[][] numberRange = {
        {4, 8},
        {3, 7},
        {1, 3},
        {0, 4},
        {7, 7}
    };

    // 1. Brute Force Approach
    public static int[] bruteForce(int[] numbers, int[][] ranges) {

        int[] result = new int[ranges.length];

        for (int i = 0; i < ranges.length; i++) {

            int start = ranges[i][0];
            int end = ranges[i][1];

            int sum = 0;

            for (int j = start; j <= end; j++) {
                sum += numbers[j];
            }

            result[i] = sum;
        }

        return result;
    }

    // 2. Optimized Approach - Prefix Sum
    public static int[] optimized(int[] numbers, int[][] ranges) {

        int n = numbers.length;

        // Build Prefix Sum Array
        int[] prefixSum = new int[n];

        prefixSum[0] = numbers[0];

        for (int i = 1; i < n; i++) {
            prefixSum[i] = prefixSum[i - 1] + numbers[i];
        }

        // Process queries
        int[] result = new int[ranges.length];

        for (int i = 0; i < ranges.length; i++) {

            int start = ranges[i][0];
            int end = ranges[i][1];

            if (start == 0) {
                result[i] = prefixSum[end];
            } else {
                result[i] = prefixSum[end] - prefixSum[start - 1];
            }
        }

        return result;
    }

    // Print Results
    public static void printResult(String approach, int[] result) {

        System.out.println("\n" + approach);

        for (int sum : result) {
            System.out.println(sum);
        }
    }

    public static void main(String[] args) {

        // Brute Force
        int[] bruteResult = bruteForce(numbers, numberRange);

        // Optimized
        int[] optimizedResult = optimized(numbers, numberRange);

        printResult("Brute Force Result:", bruteResult);

        printResult("Optimized Result:", optimizedResult);
    }
}
