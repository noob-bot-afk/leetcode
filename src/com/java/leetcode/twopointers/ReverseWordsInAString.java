package com.java.leetcode.twopointers;

public class ReverseWordsInAString {

    public static void main(String[] args) {
        System.out.println(reverseWords("  hello world  "));
    }



    public static String reverseWords(String s) {

        // Step 1. remove extra spaces
        char[] chars = removeSpaces(s).toCharArray();

        // Step 2. reverse the whole string
        reverse(chars, 0, chars.length - 1);

        // Step 3. reverse each words
        reverseEachWords(chars);

        return new String(chars);
    }

    // Remove leading, trailing, and duplicate spaces
    private static String removeSpaces(String s) {

        StringBuilder sb = new StringBuilder();

        int i = 0;
        int n = s.length();

        while (i < n) {

            // Skip leading spaces
            while (i < n && s.charAt(i) == ' ')
                i++;

            // Copy one word
            while (i < n && s.charAt(i) != ' ')
                sb.append(s.charAt(i++));

            // Skip spaces after the word
            while (i < n && s.charAt(i) == ' ')
                i++;

            // Add one space if another word exists
            if (i < n)
                sb.append(' ');
        }

        return sb.toString();
    }

    private static void reverse(char[] chars, int left, int right) {

        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;

            left++;
            right--;
        }
    }

    private static void reverseEachWords(char[] chars){

        int start = 0;

        for (int end = 0; end <= chars.length; end++) {

            if (end == chars.length || chars[end] == ' ') {
                reverse(chars, start, end - 1);
                start = end + 1;
            }
        }
    }

    

}
