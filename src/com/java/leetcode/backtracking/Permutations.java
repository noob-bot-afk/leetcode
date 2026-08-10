package com.java.leetcode.backtracking;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Permutations {
    List<List<Integer>> result = new ArrayList<>();
    List<Integer> path = new ArrayList<>();
    boolean[] used;


    public List<List<Integer>> permute(int[] nums) {
        if (nums == null || nums.length == 0) {
            return Collections.emptyList();
        }
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, new ArrayList<>(), result);
        return result;
    }

    public void backtrack(int[] nums, List<Integer> permutation, List<List<Integer>> result) {
        if (permutation.size() == nums.length) {
            result.add(new ArrayList<>(permutation));
            return;
        }
        for (int n : nums) {
            if (!permutation.contains(n)) {
                permutation.add(n);
                backtrack(nums, permutation, result);
                permutation.remove(permutation.size() - 1);
            }
        }
    }

    public static void main(String[] args) {
        Permutations test = new Permutations();
        System.out.println(test.permute2(new int[]{1, 2, 3}));
       // System.out.println(test.permute(new int[]{0, 1}));
      //  System.out.println(test.permute(new int[]{1}));
    }


    // Time complexity, what you should say in an interview: O(n⋅n!)
// For each of the n! permutations, we need O(n) work to copy curr into the answer.
// This gives us O(n⋅n!) work.

    // Two variations:
// 1. length of k: replace list.size() == nums.length with k
// 2. number can be reused: remove visited[i] check

    public List<List<Integer>> permute2(int[] nums) {
        used = new boolean[nums.length];
        backtrack(nums);
        return result;
    }

    private void backtrack(int[] nums) {
        if (path.size() == nums.length) {
            result.add(new ArrayList<>(path));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (used[i]) {
                continue;
            }

            path.add(nums[i]);
            used[i] = true;

            backtrack(nums);

            path.remove(path.size() - 1);
            used[i] = false;
        }
    }

}
