package com.java.leetcode.slidingwindow;

import java.util.*;

public class FindAllAnagramsInAString {

    public static void main(String[] args) {
        System.out.println(findAnagrams("cbaebabacd", "abc"));
    }

    public static List<Integer> findAnagrams(String s, String p) {
        int[] need = new int[26];
        int[] window = new int[26];

        List<Integer> answer = new ArrayList<>();

        for (char c : p.toCharArray()) {
            need[c - 'a']++;
        }

        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            window[c - 'a']++;

            if (right - left + 1 > p.length()) {
                window[s.charAt(left) - 'a']--;
                left++;
            }

            if (right - left + 1 == p.length()) {
                if (Arrays.equals(need, window)) {
                    answer.add(left);
                }
            }
        }
        return answer;
    }


}

