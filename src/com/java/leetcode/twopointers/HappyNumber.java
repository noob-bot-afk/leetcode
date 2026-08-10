package com.java.leetcode.twopointers;

import java.util.HashSet;
import java.util.Set;

public class HappyNumber {

    // time: O(m)
    // space: O(1)
    public boolean isHappy(int n) {
        int slow = n;
        int fast = getNext(n);

        while(slow != 1 && slow != fast){
           slow = getNext(slow);
           fast = getNext(getNext(fast));
        }

        return slow == 1;
    }

    private int getNext(int n) {
        int sum = 0;

        while(n > 0) {
            int digit = n % 10;
            sum += digit * digit;
            n = n / 10;
        }

        return sum;
    }

    // time : O(m)
    // space : O(m)
    public boolean isHappy2(int n) {
        Set<Integer> seen = new HashSet<>();

        while(n != 1 && !seen.contains(n)) {
            seen.add(n);
            n = getNext(n);
        }

        return n == 1;
    }

}
