package com.java.leetcode.array;

import java.util.ArrayList;
import java.util.List;

public class MajorityElementII {

    public static void main(String[] args) {
        System.out.println(majorityElement(new int[]{2, 1, 1, 3, 1, 4, 5, 6}));
    }

    // time complexity: O(n)
    // space complexity: O(1)
    public static List<Integer> majorityElement(int[] nums) {
        int candidate1 = 0;
        int candidate2 = 0;
        int counter1 = 0;
        int counter2 = 0;

        // First pass: find potential candidates
        for (int num : nums) {
            if (candidate1 == num) {
                counter1++;
            } else if (candidate2 == num) {
                counter2++;
            } else if (counter1 == 0) {
                candidate1 = num;
                counter1 = 1;
            } else if (counter2 == 0) {
                candidate2 = num;
                counter2 = 1;
            } else{
                    counter1--;
                    counter2--;
                }
            }

            // Second pass: verify candidates
            counter1 = 0;
            counter2 = 0;

            for (int num : nums) {
                if (num == candidate1) {
                    counter1++;
                } else if (num == candidate2) {
                    counter2++;
                }
            }

            int n = nums.length;
            List<Integer> answer = new ArrayList<>();

            if (counter1 > n / 3) {
                answer.add(candidate1);
            }

            if (counter2 > n / 3) {
                answer.add(candidate2);
            }

            return answer;
        }
    }
