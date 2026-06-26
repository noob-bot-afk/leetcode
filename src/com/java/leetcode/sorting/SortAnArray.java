package com.java.leetcode.sorting;

import java.util.Arrays;

public class SortAnArray {

    public static void main(String[] args) {
        int[] nums = new int[]{5, 1, 1, 2, 0, 0};
        System.out.println(Arrays.toString(sortArray2(nums)));
    }

    // Merge sort
    // time complexity : Work per level: O(n) * Number of levels: O(log n) = O(nlogn)
    // space complexity : O(n)
    public static int[] sortArray(int[] nums) {
        mergeSort(nums, 0, nums.length - 1);
        return nums;
    }

    private static void mergeSort(int[] nums, int left, int right) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;

        mergeSort(nums, left, mid);
        mergeSort(nums, mid + 1, right);
        merge(nums, left, mid, right);
    }

    private static void merge(int[] nums, int left, int mid, int right) {
        int[] temp = new int[right - left + 1];
        int i = left;    // pointer for left half
        int j = mid + 1; // pointer for right half
        int k = 0; // pointer for temp

        while (i <= mid && j <= right) {
            if (nums[i] <= nums[j]) {
                temp[k++] = nums[i++];
            } else {
                temp[k++] = nums[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = nums[i++];
        }

        while (j <= right) {
            temp[k++] = nums[j++];
        }

        for (int p = 0; p < temp.length; p++) {
            nums[left + p] = temp[p];
        }
    }

    // Quick sort
    public static int[] sortArray0(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        return quickSort(nums, left, right);
    }

    private static int[] quickSort(int[] nums, int left, int right) {
        if (left >= right) return nums;
        int pivot = nums[right];
        int i = left;

        for (int j = left; j < right; j++) {
            if (nums[j] <= pivot) {
                swap(nums, i, j);
                i++;
            }
        }
        swap(nums, i, right);
        quickSort(nums, left, i - 1);
        quickSort(nums, i + 1, right);
        return nums;
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }


    // Heap sort
    // time complexity: O(nlogn)
    // space complexity: O(1)
    public static int[] sortArray2(int[] nums) {
        int n = nums.length;

        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(nums, n, i);
        }

        for (int i = n - 1; i > 0; i--) {
            swap(nums, 0, i);
            heapify(nums, i, 0);
        }

        return nums;
    }

    private static void heapify(int[] nums, int heapSize, int root) {
        int largest = root;
        int left = 2 * root + 1;
        int right = 2 * root + 2;

        if (left < heapSize && nums[left] > nums[largest]) {
            largest = left;
        }

        if (right < heapSize && nums[right] > nums[largest]) {
            largest = right;
        }

        if (largest != root) {
            swap(nums, root, largest);
            heapify(nums, heapSize, largest);
        }
    }

}
