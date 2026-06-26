package com.java.leetcode.hash;

import java.util.HashMap;
import java.util.Map;



// time complexity: O(n)
// space: O(min(n, p)) (hash map of prefix remainders)
public class MakeSumDivisibleByP {

    // (prefix[j] - prefix[i]) % p = remainder
    // prefix[j] - prefix[i] ≡ remainder (mod p)
    // prefix[j] ≡ prefix[i] + remainder (mod p)
    // prefix[i] ≡ prefix[j] - remainder (mod p)
    // prefix[i] % p = (prefix[j] - remainder) % p
    // prefix[i] % p = (currentMod - remainder) % p
    // target = (currentMod - remainder + p) % p

    public int minSubarray(int[] nums, int p) {
        long total = 0;

        for (int num : nums) {
            total += num;
        }

        int remainder = (int) (total % p);
        if (remainder == 0) return 0;

        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);

        long prefixSum = 0;
        int minLength = nums.length;
        for (int i = 0; i < nums.length; i++) {
            prefixSum += nums[i];
            int currentMod = (int)(prefixSum % p);
            int target = (currentMod - remainder + p) % p;

            if (map.containsKey(target)) {
                minLength = Math.min(minLength, i - map.get(target));
            }

            map.put(currentMod, i);
        }

        return minLength == nums.length ? -1 : minLength;
    }
}

