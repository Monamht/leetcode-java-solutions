import java.util.Scanner;
/**
 * Checks whether the i-th bit (0-based from right) is Set (1) or Unset (0).
 * Supports both decimal integer input and binary string input.
 *
 * Time Complexity:  O(1) for integer input, O(N) for binary string input
 * Space Complexity: O(1)
 */
public class CheckIthBit {

    // Approach 1: Input is a decimal integer (e.g., n = 13, i = 2)
    public static void checkBit(int n, int i) {
        if ((n & (1 << i)) != 0) {
            System.out.println(n + " (bit " + i + ") -> Set (1)");
        } else {
            System.out.println(n + " (bit " + i + ") -> Unset (0)");
        }
    }

    // Approach 2: Input is a binary string (e.g., binaryStr = "1101", i = 2)
    public static void checkBit(String binaryStr, int i) {
        int n = Integer.parseInt(binaryStr, 2);
        if ((n & (1 << i)) != 0) {
            System.out.println(binaryStr + " (bit " + i + ") -> Set (1)");
        } else {
            System.out.println(binaryStr + " (bit " + i + ") -> Unset (0)");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- Method 1: Integer Input ---
        System.out.print("Enter a decimal integer and bit position i (e.g., 13 2): ");
        int num = sc.nextInt();
        int pos1 = sc.nextInt();
        checkBit(num, pos1);

        // --- Method 2: Binary String Input ---
        System.out.print("Enter a binary string and bit position i (e.g., 1101 1): ");
        String binaryStr = sc.next();
        int pos2 = sc.nextInt();
        checkBit(binaryStr, pos2);

        sc.close();
    }
}
