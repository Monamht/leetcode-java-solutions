/**
 * Checks whether a given number is a power of 2 using bitwise manipulation.
 * Supports both decimal integer input and binary string input.
 *
 * Time Complexity:  O(1) for integer input, O(N) for binary string input
 * Space Complexity: O(1)
 */
import java.util.Scanner;
public class PowerOfTwoCheck {

    // Approach 1: Input is a decimal integer (e.g., 8, 13, 16)
    public static void checkPowerOfTwo(int n) {
        if (n > 0 && (n & (n - 1)) == 0) {
            System.out.println(n + " -> Power of 2");
        } else {
            System.out.println(n + " -> Not power of 2");
        }
    }

    // Approach 2: Input is a binary string (e.g., "1000", "1101")
    public static void checkPowerOfTwo(String binaryStr) {
        int n = Integer.parseInt(binaryStr, 2);
        if (n > 0 && (n & (n - 1)) == 0) {
            System.out.println(binaryStr + " -> Power of 2");
        } else {
            System.out.println(binaryStr + " -> Not power of 2");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- Method 1: Integer Input ---
        System.out.print("Enter a decimal integer (e.g., 16): ");
        int num = sc.nextInt();
        checkPowerOfTwo(num);

        // --- Method 2: Binary String Input ---
        System.out.print("Enter a binary string (e.g., 1101): ");
        String binaryStr = sc.next();
        checkPowerOfTwo(binaryStr);

        sc.close();
    }
}
