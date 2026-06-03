package com.indivaragroup.question_2;

import java.util.Arrays;

public class LongestConsecutiveSequence {
    public static void main(String[] args) {
        int[] nums = {100, 4, 200, 1, 3, 2};
        int n = nums.length;

        if (n == 0) return;

        Arrays.sort(nums);

        int lasSmaller = Integer.MIN_VALUE;
        int current = 0;
        int longest = 1;

        String currentSeq = "";
        String longestSeq = "";

        for (int i = 0; i < n; i++) {
            if (nums[i] - 1 == lasSmaller) {
                current = current + 1;
                lasSmaller = nums[i];
                currentSeq = currentSeq + nums[i];
            } else if (nums[i] != lasSmaller) {
                current = 1;
                lasSmaller = nums[i];
                currentSeq = String.valueOf(nums[i]);
            }
            if (current > longest) {
                longest = current;
                longestSeq = currentSeq;
            }
        }

        System.out.println(longestSeq);
    }
}