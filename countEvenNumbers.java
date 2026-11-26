
/*
 * Problem: Count Even Numbers in an Array
 *
 * Description:
 * Given an array of integers, count and return
 * the total number of even numbers in the array.
 *
 * Example:
 * Input:  [1, 2, 3, 4, 5, 6, 7, 9, 10]
 * Output: 4
 *
 * Approach:
 * Initialize a counter variable to 0.
 * Iterate through each element in the array.
 * Check whether each element is divisible by 2.
 * If the remainder is 0, increment the counter.
 * Return the final count.
 *
 * Concepts:
 * - Arrays
 * - For loops
 * - If conditions
 * - Modulus operator (%)
 * - Counter variables
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */

public class countEvenNumbers {

    // Counts and returns the number of even elements in the array.
    public static int even(int[] numbers) {

        int evencount = 0;

        // Iterate through every element in the array.
        for (int i = 0; i < numbers.length; i++) {

            // Check whether the number is divisible by 2.
            if (numbers[i] % 2 == 0) {

                // Increment the counter if the number is even.
                evencount = evencount + 1;
            }
        }

        return evencount;
    }

    public static void main(String[] args) {

        // Create an integer array.
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 9, 10};

        // Call the method and print the number of even elements.
        System.out.println(even(numbers));
    }
}
