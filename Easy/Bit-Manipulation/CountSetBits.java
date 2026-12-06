/**
 * Counts the total number of set bits (1s) in a number using Brian Kernighan's Algorithm.
 * Formula: Repeatedly apply n = n & (n - 1) until n becomes 0.
 *
 * Time Complexity:  O(K) where K is the number of set bits (at most O(log N))
 * Space Complexity: O(1)
 */
import jav.util.Scanner;
public class CountSetBits {

    // Approach 1: Input is a decimal integer (e.g., 13 [1101] -> 3)
    public static void countBits(int n) {
        int original = n;
        int count = 0;
        while (n > 0) {
            n = n & (n - 1); // Removes the rightmost set bit
            count++;
        }
        System.out.println(original + " -> Total Set Bits: " + count);
    }

    // Approach 2: Input is a binary string (e.g., "1101" -> 3)
    public static void countBits(String binaryStr) {
        int n = Integer.parseInt(binaryStr, 2);
        int count = 0;
        while (n > 0) {
            n = n & (n - 1);
            count++;
        }
        System.out.println(binaryStr + " -> Total Set Bits: " + count);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- Method 1: Integer Input ---
        System.out.print("Enter a decimal integer (e.g., 13): ");
        int num = sc.nextInt();
        countBits(num);

        // --- Method 2: Binary String Input ---
        System.out.print("Enter a binary string (e.g., 1101): ");
        String binaryStr = sc.next();
        countBits(binaryStr);

        sc.close();
    }
}
