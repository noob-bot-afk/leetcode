package com.java.leetcode.twopointers;

public class ContainerWithMostWater {
    public static void main(String[] args) {
        int[] height = new int[]{1,8,6,2,5,4,8,3,7};
        System.out.println(maxArea(height));
    }

    public static int maxArea(int[] height) {
        int maxArea = 0;
        int n = height.length;

        for (int i = 0; i < n; i++) {
            int right = i + 1;
            while (right < n && height[right] < height[i]) {
                right++;
            }

            int rightArea = (right - 1 - i) * height[i];

            int left = i - 1;

            while(left >= 0 && height[left] >= height[i]) {
                left--;
            }

            int leftArea = (i - left - 1) * height[i];

            maxArea = Math.max(Math.max(maxArea, rightArea), leftArea);
        }

        return maxArea;
    }



}
