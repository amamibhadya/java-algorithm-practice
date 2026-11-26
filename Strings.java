
/*
 * Problem: Reverse a String
 *
 * Description:
 * Given a string, reverse the order of its characters
 * and return the reversed string.
 *
 * Example:
 * Input:  "hello"
 * Output: "olleh"
 *
 * Approach:
 * Use a StringBuilder to store the reversed string.
 * Iterate through the original string from the last
 * character to the first character.
 * Append each character to the StringBuilder.
 * Return the reversed string.
 *
 * Concepts:
 * - Strings
 * - StringBuilder
 * - String length
 * - charAt()
 * - For loops
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */

public class Strings {

    // Reverses the given string.
    public static String reverseString(String text) {

        // Create a StringBuilder to store the reversed string.
        StringBuilder reversed = new StringBuilder();

        // Start from the last character and move backwards.
        for (int i = text.length() - 1; i >= 0; i--) {

            // Append the current character.
            reversed.append(text.charAt(i));
        }

        // Convert StringBuilder into a String and return it.
        return reversed.toString();
    }

    public static void main(String[] args) {

        // Create a sample string.
        String text = "hello";

        // Call the method and print the reversed string.
        System.out.println(reverseString(text));
    }
}
