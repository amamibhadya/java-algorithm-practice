

/*
 * Problem: Calculate the Sum of Array Elements
 *
 * Description:
 * Given an array of integers, calculate and return
 * the sum of all elements in the array.
 *
 * Example:
 * Input:  [1, 2, 3, 4, 5]
 * Output: 15
 *
 * Approach:
 * Initialize sum to 0 and iterate through the array.
 * Add each element to sum and return the final result.
 *
 * Concepts:
 * - Arrays
 * - For loops
 * - Methods
 * - Accumulator variable
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */

public class Arrays {

    public static int calculateSum(int[] numbers) {

        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            sum = sum + numbers[i];
        }

        return sum;
    }

    public static void main(String[] args) {

        int[] numbers = {1, 2, 3, 4, 5};

        System.out.println(calculateSum(numbers));
    }
}