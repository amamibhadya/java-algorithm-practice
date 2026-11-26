/*
 * Problem: Smallest Positive Integer
 *
 * Description:
 * Given an array of N integers, find the smallest
 * positive integer (greater than 0) that does not
 * occur in the array.
 *
 * Example:
 * Input:  [1, 3, 6, 4, 1, 2]
 * Output: 5
 *
 * Concepts:
 * - Arrays
 * - Sorting / HashSet
 * - Searching
 * - Time and space complexity
 */

public class SmallestNumber {

    public static int findSmallest(int[] numbers) {

        int smallest = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i]< smallest){
                smallest = numbers[i];
            }
            

            // Write your logic here

        }

        return smallest;
    }

    public static void main(String[] args) {

        int[] numbers = {34, 12, 56, 7, 89, 23};

        System.out.println(findSmallest(numbers));
    }
}