package com.java.leetcode.twopointers;

public class TwoSumII {

    // time complexity:  O(n)
    // space complexity: O(1)
    public int[] twoSum(int[] numbers, int target) {
        int n = numbers.length;
        int left = 0;
        int right = n - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum < target) {
                left++;
            } else if (sum > target) {
                right--;
            } else {
                return new int[]{left + 1, right + 1};
            }
        }

        return new int[]{left + 1, right + 1};
    }
}
