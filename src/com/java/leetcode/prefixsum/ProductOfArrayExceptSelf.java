package com.java.leetcode.prefixsum;

import java.util.Arrays;

/**
 * For each index i, the answer is:
 *
 * (product of everything to the left)
 * ×
 * (product of everything to the right)
 */
public class ProductOfArrayExceptSelf {
    public static void main(String[] args) {
        int[] nums = new int[]{1,2,3,4};
        System.out.println(Arrays.toString(productExceptSelf(nums)));
    }

    public static int[] productExceptSelf(int[] nums) {
        int n = nums.length;

        int[] prefixProduct = new int[n];
        int[] suffixProduct = new int[n];
        int[] answer = new int[n];
        for(int i = 0; i < n; i++) {
            prefixProduct[i] = i == 0 ? 1 : prefixProduct[i - 1] * nums[i - 1];
        }

        for(int i = n - 1; i >= 0; i--) {
            suffixProduct[i] = i == n - 1 ? 1 : suffixProduct[i + 1] * nums[i + 1];
        }

        for(int i = 0; i < n; i++) {
            answer[i] = prefixProduct[i] * suffixProduct[i];
        }

        return answer;
    }

}
