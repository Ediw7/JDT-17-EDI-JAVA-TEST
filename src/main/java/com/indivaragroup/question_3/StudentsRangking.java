package com.indivaragroup.question_3;

import java.util.Arrays;

public class StudentsRangking {
    public static void main(String[] args) {
        int[] scores = {90,70,80,100};
        int n = scores.length;
        int[] ranks = new int[n];

        for (int i = 0; i < n; i++){
            int rank = 1;
            for (int j = 0; j < n; j++){
                if (scores[j] > scores[i]){
                    rank++;
                }
            }
            ranks[i] = rank;
        }
        System.out.println(Arrays.toString(ranks));

    }

}
