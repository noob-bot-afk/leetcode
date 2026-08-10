package com.java.leetcode.slidingwindow;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstringWithoutRepeatingCharacters {
    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring2("pwwkew"));
    }

    public static int lengthOfLongestSubstring(String s) {
        int maxLen = 0;
        int left = 0;

        Set<Character> seen = new HashSet<>();

        for(int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);


            while(seen.contains(c)){
                seen.remove(s.charAt(left));
                left++;
            }
            seen.add(c);
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }



    public static int lengthOfLongestSubstring2(String s) {
        int[] lastIndex = new int[128];

        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            int index = c - 'a';

            if (lastIndex[index] < right) {
                left = Math.max(left, lastIndex[index] + 1);
            }

            lastIndex[index] = right;
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }




}
