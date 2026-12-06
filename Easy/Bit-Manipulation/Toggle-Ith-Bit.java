/**
 * Toggles (flips) the i-th bit (0-based from right): 1 becomes 0, and 0 becomes 1.
 * Formula: n ^ (1 << i)
 *
 * Time Complexity:  O(1) for integer input, O(N) for binary string input
 * Space Complexity: O(1)
 */
import java.util.Scanner;
public class ToggleIthBit {

    // Approach 1: Input is a decimal integer (e.g., n = 13, i = 2 -> 9)
    public static void toggleBit(int n, int i) {
        int result = n ^ (1 << i);
        System.out.println(n + " -> " + result + " (Binary: " + Integer.toBinaryString(result) + ")");
    }

    // Approach 2: Input is a binary string (e.g., binaryStr = "1101", i = 2 -> "1001")
    public static void toggleBit(String binaryStr, int i) {
        int n = Integer.parseInt(binaryStr, 2);
        int result = n ^ (1 << i);
        System.out.println(binaryStr + " -> " + Integer.toBinaryString(result) + " (Decimal: " + result + ")");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- Method 1: Integer Input ---
        System.out.print("Enter a decimal integer and bit position i (e.g., 13 2): ");
        int num = sc.nextInt();
        int pos1 = sc.nextInt();
        toggleBit(num, pos1);

        // --- Method 2: Binary String Input ---
        System.out.print("Enter a binary string and bit position i (e.g., 1101 1): ");
        String binaryStr = sc.next();
        int pos2 = sc.nextInt();
        toggleBit(binaryStr, pos2);

        sc.close();
    }
}
