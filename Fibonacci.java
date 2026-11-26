
/*
 * Problem: Fibonacci Series
 *
 * Description:
 * Calculate the Fibonacci number at a given position.
 * Each number is the sum of the two preceding numbers.
 *
 * Approach:
 * Uses recursion to calculate Fibonacci numbers.
 *
 * Concepts:
 * - Recursion
 * - Methods
 * - Conditional statements
 */
public class Fibonacci{
    public static int fibonacci(int n){
        if (n==0){
            return 0;
        }
        if (n==1){
            return 1;
        }
        return fibonacci (n-1) + fibonacci(n-2)
    }
    public static void main(String[] args){
        System.out.println(fibonacci(5));
    }
}