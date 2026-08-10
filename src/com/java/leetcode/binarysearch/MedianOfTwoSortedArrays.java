package com.java.leetcode.binarysearch;

public class MedianOfTwoSortedArrays {

    public static void main(String[] args) {
        int[] nums1 = new int[] {1, 2};
        int[] nums2 = new int[] {3, 4};

        System.out.println(findMedianSortedArrays(nums1, nums2));
    }



    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] nums = merge(nums1, nums2);
        int k = nums.length;

        if(k % 2 == 0) {
            return (double)(nums[k/2 - 1] + nums[k/2]) / 2;
        } else {
            return (double) nums[k/2];
        }
    }

    private static int[] merge(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        int[] temp = new int[m+n];

        int i = 0;
        int j = 0;
        int k = 0;
        while(i < m && j < n) {
            if(nums1[i] <= nums2[j]) {
                temp[k++] = nums1[i++];
            } else{
                temp[k++] = nums2[j++];
            }
        }

        while(i < m) {
            temp[k++] = nums1[i++];
        }

        while(j < n) {
            temp[k++] = nums2[j++];
        }

        return temp;
    }









}
