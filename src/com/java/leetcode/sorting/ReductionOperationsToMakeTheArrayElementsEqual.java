package com.java.leetcode.sorting;

import java.util.Arrays;

public class ReductionOperationsToMakeTheArrayElementsEqual {
    public static void main(String[] args) {
        int[] nums = new int[]{1,1,2,2,3};
        System.out.println(reductionOperations(nums));
    }


    public static int reductionOperations(int[] nums) {
        Arrays.sort(nums);

        int level = 0;
        int answer = 0;
        for(int i = 1; i < nums.length; i++) {
            if(nums[i] != nums[i - 1]) {
                level++;
            }
            answer += level;
        }
        return answer;
    }


}
