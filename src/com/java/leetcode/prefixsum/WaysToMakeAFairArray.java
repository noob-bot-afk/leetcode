package com.java.leetcode.prefixsum;

/**
 * Input: nums = [2,1,6,4]
 * Output: 1
 * Explanation:
 * Remove index 0: [1,6,4] -> Even sum: 1 + 4 = 5. Odd sum: 6. Not fair.
 * Remove index 1: [2,6,4] -> Even sum: 2 + 4 = 6. Odd sum: 6. Fair.
 * Remove index 2: [2,1,4] -> Even sum: 2 + 4 = 6. Odd sum: 1. Not fair.
 * Remove index 3: [2,1,6] -> Even sum: 2 + 6 = 8. Odd sum: 1. Not fair.
 * There is 1 index that you can remove to make nums fair.
 */
public class WaysToMakeAFairArray {

    public int waysToMakeFair(int[] nums) {
        int n = nums.length;

        long totalEven = 0;
        long totalOdd = 0;
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                totalEven += nums[i];
            } else {
                totalOdd += nums[i];
            }
        }

        long leftEven = 0;
        long leftOdd = 0;
        long rightEven = totalEven;
        long rightOdd = totalOdd;
        int answer = 0;

        for (int i = 0; i < n; i++) {
            // Remove current element from the right side
            if (i % 2 == 0) {
                rightEven -= nums[i];
            } else {
                rightOdd -= nums[i];
            }

            // After removal, right side indices change parity
            long newEven = leftEven + rightOdd;
            long newOdd = leftOdd + rightEven;
            if (newEven == newOdd) {
                answer++;
            }

            // Move current element to the left side
            if (i % 2 == 0) {
                leftEven += nums[i];
            } else {
                leftOdd += nums[i];
            }
        }

        return answer;
    }


}
