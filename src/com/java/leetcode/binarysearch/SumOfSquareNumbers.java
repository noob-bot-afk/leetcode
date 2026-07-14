package com.java.leetcode.binarysearch;

public class SumOfSquareNumbers {

    public static void main(String[] args) {
        System.out.println(judgeSquareSum(5));
    }
    // Complexity
    // Time: O(√c)
    // Space: O(1)
    public static boolean judgeSquareSum(int c) {
        // Two pointers
        long a = 0;
        long b = (long) Math.sqrt(c);

        while (a <= b) {
            long sum = a * a + b * b;
            if (sum == c) {
                return true;
            } else if (sum < c) {
                a++;
            } else {
                b--;
            }
        }
        return false;
    }


}
