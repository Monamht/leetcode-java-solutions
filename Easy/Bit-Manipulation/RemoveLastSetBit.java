/**
 * Removes (clears to 0) the rightmost set bit (1) of a number.
 * Formula: n & (n - 1)
 *
 * Time Complexity:  O(1) for integer input, O(N) for binary string input
 * Space Complexity: O(1)
 */
import java.util.Scanner;
public class RemoveLastSetBit {

    // Approach 1: Input is a decimal integer (e.g., 12 [1100] -> 8)
    public static void removeLastSetBit(int n) {
        int result = n & (n - 1);
        System.out.println(n + " -> " + result + " (Binary: " + Integer.toBinaryString(result) + ")");
    }

    // Approach 2: Input is a binary string (e.g., "1100" -> "1000")
    public static void removeLastSetBit(String binaryStr) {
        int n = Integer.parseInt(binaryStr, 2);
        int result = n & (n - 1);
        System.out.println(binaryStr + " -> " + Integer.toBinaryString(result) + " (Decimal: " + result + ")");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- Method 1: Integer Input ---
        System.out.print("Enter a decimal integer (e.g., 12): ");
        int num = sc.nextInt();
        removeLastSetBit(num);

        // --- Method 2: Binary String Input ---
        System.out.print("Enter a binary string (e.g., 1100): ");
        String binaryStr = sc.next();
        removeLastSetBit(binaryStr);

        sc.close();
    }
}
