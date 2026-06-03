package com.indivaragroup.question_15;

import java.util.Arrays;

public class DuplicateDetector {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 2, 4, 1};
        Arrays.sort(nums);
        int[] duplicateNumber = new int[nums.length];
        int totalDuplicate = 0;

        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                if (i == 0 || nums[i] != nums[i - 1]) {
                    duplicateNumber[totalDuplicate] = nums[i];
                    totalDuplicate++;
                }
            }
        }
        int[] results = Arrays.copyOf(duplicateNumber, totalDuplicate);
        System.out.println(Arrays.toString(results));
    }
}