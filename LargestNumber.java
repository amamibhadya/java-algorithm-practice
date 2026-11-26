
/*
 * Problem: Find the Largest Number in an Array
 *
 * Description:
 * Given an array of integers, find and return
 * the largest element in the array.
 *
 * Example:
 * Input:  [12, 45, 7, 89, 23]
 * Output: 89
 *
 * Approach:
 * Initialize the largest variable with the first
 * element of the array.
 *
 * Iterate through the remaining elements.
 * If an element is greater than the current largest
 * value, update the largest variable.
 *
 * Concepts:
 * - Arrays
 * - For loops
 * - If conditions
 * - Variable comparison
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */

public class LargestNumber {

    // Finds and returns the largest element in the array.
    public static int findLargest(int[] numbers) {

        // Assume the first element is the largest initially.
        int largest = numbers[0];

        // Start from index 1 because index 0 is already considered.
        for (int i = 1; i < numbers.length; i++) {

            // Compare the current element with the largest value.
            if (numbers[i] > largest) {

                // Update largest if a bigger element is found.
                largest = numbers[i];
            }
        }

        return largest;
    }

    public static void main(String[] args) {

        // Create an integer array.
        int[] numbers = {12, 45, 7, 89, 23};

        // Call the method and print the largest number.
        System.out.println(findLargest(numbers));
    }
}
