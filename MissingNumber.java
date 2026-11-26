/*
 * Problem: Find the Missing Number
 *
 * Description:
 * Find the missing number in a sequence of integers.
 *
 * Approach:
 * Iterate through the array and identify the number
 * that is missing from the expected sequence.
 *
 * Concepts:
 * - Arrays
 * - Loops
 * - Conditional statements
 */

public static int findMissing(int[] numbers) {
   

    int n = numbers.length + 1;

    int expectedSum = n * (n + 1) / 2;

    int actualSum = 0;

    for (int i = 0; i < numbers.length; i++) {
        actualSum = actualSum + numbers[i];

        // What should we add to actualSum?

    }
    if(actualSum != expectedSum){
        return expectedSum-actualSum;
    }
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 5, 6};

        System.out.println(findMissing(numbers));
    }

    return expectedSum - actualSum;
}