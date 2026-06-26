package com.java.leetcode.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MinimumAbsoluteDifference {


    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        Arrays.sort(arr);

        int minAbsDiff = Integer.MAX_VALUE;

        for(int i = 0; i < arr.length - 1; i++) {
            minAbsDiff = Math.min(minAbsDiff, arr[i + 1] - arr[i]);
        }

        List<List<Integer>> result = new ArrayList<>();
        for(int i = 0; i < arr.length - 1; i++) {
            if(arr[i + 1] - arr[i] == minAbsDiff) {
                result.add(Arrays.asList(arr[i],arr[i+1]));
            }
        }

        return result;
    }
}
