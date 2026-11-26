
/*
 * Problem: Sort an Array Using Bubble Sort
 *
 * Description:
 * Given an array of integers, arrange the elements
 * in ascending order (from smallest to largest).
 *
 * Example:
 * Input:  [5, 2, 8, 1, 3]
 * Output: [1, 2, 3, 5, 8]
 *
 * Approach:
 * Compare adjacent elements in the array.
 * If the current element is greater than the next
 * element, swap their positions.
 *
 * Repeat this process until the array is sorted.
 *
 * Concepts:
 * - Arrays
 * - Nested loops
 * - Conditional statements
 * - Swapping elements
 * - Sorting algorithms
 *
 * Time Complexity:
 * - Best Case: O(N) with the optimized version
 * - Average Case: O(N²)
 * - Worst Case: O(N²)
 *
 * Space Complexity: O(1)
 */

public class Sorting {

    // Sorts the array in ascending order using Bubble Sort.
    public static void bubbleSort(int[] numbers) {

        int n = numbers.length;

        // Repeat the sorting process until all elements are sorted.
        for (int i = 0; i < n - 1; i++) {

            boolean swapped = false;

            // Compare adjacent elements.
            for (int j = 0; j < n - i - 1; j++) {

                // Swap if the current element is greater.
                if (numbers[j] > numbers[j + 1]) {

                    int temp = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;

                    swapped = true;
                }
            }

            // Stop early if no swapping occurred.
            if (!swapped) {
                break;
            }
        }
    }

    public static void main(String[] args) {

        // Create an unsorted integer array.
        int[] numbers = {5, 2, 8, 1, 3};

        // Sort the array.
        bubbleSort(numbers);

        // Print the sorted array.
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
    }
}
