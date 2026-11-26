
/*
 * Problem: Count Frequency of Elements Using HashMap
 *
 * Description:
 * Given an array of integers, count how many times
 * each number appears in the array.
 *
 * Example:
 * Input:  [1, 2, 2, 3, 1, 4, 2]
 *
 * Output:
 * 1 appears 2 times
 * 2 appears 3 times
 * 3 appears 1 time
 * 4 appears 1 time
 *
 * Approach:
 * Use a HashMap to store each number as a key
 * and its frequency as the corresponding value.
 *
 * Iterate through the array and update the frequency
 * of each number using the getOrDefault() method.
 *
 * Concepts:
 * - HashMap
 * - Key-value pairs
 * - put()
 * - getOrDefault()
 * - containsKey()
 * - Iteration
 *
 * Time Complexity: O(N) average
 * Space Complexity: O(N)
 */

import java.util.HashMap;
import java.util.Map;

public class HashMapPractice {

    public static void countFrequency(int[] numbers) {

        // Create a HashMap to store numbers and their frequencies.
        HashMap<Integer, Integer> frequency = new HashMap<>();

        // Iterate through each number in the array.
        for (int i = 0; i < numbers.length; i++) {

            // Get the current frequency or 0 if the number is not present.
            int count = frequency.getOrDefault(numbers[i], 0);

            // Update the frequency of the current number.
            frequency.put(numbers[i], count + 1);
        }

        // Display each number and its frequency.
        for (Map.Entry<Integer, Integer> entry : frequency.entrySet()) {

            System.out.println(
                entry.getKey() + " appears " +
                entry.getValue() + " times"
            );
        }
    }

    public static void main(String[] args) {

        // Create an integer array.
        int[] numbers = {1, 2, 2, 3, 1, 4, 2};

        // Call the frequency counting method.
        countFrequency(numbers);
    }
}
