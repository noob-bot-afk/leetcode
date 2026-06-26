package com.java.leetcode.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MergeIntervals {


    public int[][] merge2(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0],b[0]));
        List<int[]> result = new ArrayList<>();

        for(int[] interval : intervals) {
            if(result.isEmpty() || result.get(result.size() - 1)[1] < interval[0]) {
                result.add(interval);
            }else{
                result.get(result.size() - 1)[1] = Math.max(result.get(result.size() - 1)[1], interval[1]);
            }
        }

        return result.toArray(new int[result.size()][]);
    }


    public int[][] merge1(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0])); // Arrays.sort(intervals, (a,b) -> a[0] - b[0])

        List<int[]> result = new ArrayList<>();

        int start = intervals[0][0];
        int end = intervals[0][1];

        for(int i = 1; i < intervals.length; i++) {
            int curStart = intervals[i][0];
            int curEnd = intervals[i][1];

            // 有重叠
            if(curStart <= end) {
                end = Math.max(end, curEnd);
            } else{
                // 无重叠，保留当前区间
                result.add(new int[]{start, end});

                start = curStart;
                end = curEnd;
            }
        }

        // 加入最后一个区间
        result.add(new int[]{start, end});
        return  result.toArray(new int[result.size()][]);
    }


}
