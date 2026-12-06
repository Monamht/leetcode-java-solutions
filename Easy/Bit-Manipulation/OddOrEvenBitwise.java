/**
 * Checks whether a number is Odd or Even using the Bitwise AND (&) operator.
 * Logic: The rightmost bit (LSB) is always 1 for odd numbers and 0 for even numbers.
 * Formula: (n & 1) == 1 -> Odd, else Even
 *
 * Time Complexity:  O(1) for integer input, O(N) for binary string input
 * Space Complexity: O(1)
 */
import java.util.Scanner;
public class OddOrEvenBitwise {

    // Approach 1: Input is a decimal integer (e.g., 13 -> Odd, 12 -> Even)
    public static void checkOddEven(int n) {
        if ((n & 1) == 1) {
            System.out.println(n + " -> Odd");
        } else {
            System.out.println(n + " -> Even");
        }
    }

    // Approach 2: Input is a binary string (e.g., "1101" -> Odd, "1100" -> Even)
    public static void checkOddEven(String binaryStr) {
        int n = Integer.parseInt(binaryStr, 2);
        if ((n & 1) == 1) {
            System.out.println(binaryStr + " -> Odd");
        } else {
            System.out.println(binaryStr + " -> Even");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- Method 1: Integer Input ---
        System.out.print("Enter a decimal integer (e.g., 13): ");
        int num = sc.nextInt();
        checkOddEven(num);

        // --- Method 2: Binary String Input ---
        System.out.print("Enter a binary string (e.g., 1100): ");
        String binaryStr = sc.next();
        checkOddEven(binaryStr);

        sc.close();
    }
}
