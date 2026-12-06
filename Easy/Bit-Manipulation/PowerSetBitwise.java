/**
 * Generates all possible subsets (Power Set) of an array or string using bitmasks.
 * Logic: For N elements, there are 2^N subsets (from 0 to (1 << N) - 1).
 *        Each set bit at index i indicates that the i-th element is included.
 *
 * Time Complexity:  O(N * 2^N)
 * Space Complexity: O(1) auxiliary space (excluding output printing)
 */
import java.util.Scanner;
public class PowerSetBitwise {

    // Approach 1: Input is a String (e.g., "abc" -> "", "a", "b", "ab", "c", "ac", "bc", "abc")
    public static void printPowerSet(String str) {
        int n = str.length();
        int totalSubsets = 1 << n; // 2^n subsets

        System.out.println("Power Set of \"" + str + "\":");
        for (int mask = 0; mask < totalSubsets; mask++) {
            StringBuilder subset = new StringBuilder();
            for (int i = 0; i < n; i++) {
                // Check if the i-th bit is set in mask
                if ((mask & (1 << i)) != 0) {
                    subset.append(str.charAt(i));
                }
            }
            System.out.println("\"" + subset + "\"");
        }
    }

    // Approach 2: Input is an Integer Array (e.g., {1, 2, 3})
    public static void printPowerSet(int[] arr) {
        int n = arr.length;
        int totalSubsets = 1 << n; // 2^n subsets

        System.out.println("Power Set of array:");
        for (int mask = 0; mask < totalSubsets; mask++) {
            System.out.print("[ ");
            for (int i = 0; i < n; i++) {
                // Check if the i-th bit is set in mask
                if ((mask & (1 << i)) != 0) {
                    System.out.print(arr[i] + " ");
                }
            }
            System.out.println("]");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- Method 1: String Input ---
        System.out.print("Enter a string (e.g., abc): ");
        String str = sc.next();
        printPowerSet(str);

        // --- Method 2: Integer Array Input ---
        System.out.print("Enter array size (e.g., 3): ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.print("Enter " + size + " integers (e.g., 1 2 3): ");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        printPowerSet(arr);

        sc.close();
    }
}
