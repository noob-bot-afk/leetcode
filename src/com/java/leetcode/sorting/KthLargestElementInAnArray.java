package com.java.leetcode.sorting;

import java.util.PriorityQueue;

public class KthLargestElementInAnArray {

    // Use minimum heap
    // time complexity: O(nlogk)
    // space complexity: O(k)
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for(int num : nums) {
            minHeap.offer(num);

            if(minHeap.size() > k) {
                minHeap.poll();
            }
        }

        return minHeap.peek();
    }

    // Use maximum heap
    // time complexity: 建堆: O(n)
    // 弹出k-1次: O(k log n)
    // 总计: O(n + k log n)
    // space complexity: O(n)
    public int findKthLargest2(int[] nums, int k) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a,b) -> b - a);

        for(int num : nums){
            maxHeap.offer(num);
        }

        for(int i = 1; i < k; i++) {
            maxHeap.poll();
        }

        return maxHeap.peek();
    }

    // Use quick select, but this will cause time limit exceeds for some extreme cases
    public int findKthLargest3(int[] nums, int k) {
        int left = 0;
        int right = nums.length - 1;
        int target = nums.length - k;

        while (left <= right) {

            int pivotIndex = partition(nums, left, right);

            if (pivotIndex == target) {
                return nums[pivotIndex];
            } else if (pivotIndex < target) {
                left = pivotIndex + 1;
            } else {
                right = pivotIndex - 1;
            }
        }
        return -1;
    }

    private int partition(int[] nums, int left, int right){
        int pivot = nums[right];

        int i = left;
        for(int j = left; j < right; j++){
            if(nums[j] <= pivot){
                swap(nums, i, j);
                i++;
            }
        }

        swap(nums, i, right);
        return i;
    }

    private void swap(int[] nums, int i, int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }


}
