package com.indivaragroup.question_8;

public class SecondLargestNumber {
    public static void main(String[] args) {
        int[] nums = {5, 1, 9, 7};
        int biggest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int n : nums) {
            if (n > biggest) {
                secondLargest = biggest;
                biggest = n;
            } else if (n > secondLargest && n != biggest) {
                secondLargest = n;
            }
        }
        System.out.println(secondLargest);
    }
}