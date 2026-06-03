package com.indivaragroup.question_19;

import java.util.Arrays;

public class LeaderboardRanking {
    public static void main(String[] args) {
        int[] scores = {100, 90, 90, 80};
        int[] ranks = new int[scores.length];

        for (int i = 0; i < scores.length; i++) {
            int rankingNow = 1;

            for (int j = 0; j < scores.length; j++) {
                if (scores[j] > scores[i]) {
                    rankingNow++;
                }
            }

            ranks[i] = rankingNow;
        }
        System.out.println(Arrays.toString(ranks));
    }
}