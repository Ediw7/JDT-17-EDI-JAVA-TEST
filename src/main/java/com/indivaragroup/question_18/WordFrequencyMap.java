package com.indivaragroup.question_18;

import java.util.HashMap;
import java.util.Map;

public class WordFrequencyMap {
    public static void main(String[] args) {
        String sentence = "java java python";
        String[] words = sentence.split(" ");
        Map<String, Integer> wordCount = new HashMap<>();

        for (String word : words) {
            if (wordCount.containsKey(word)) {
                int jumlahLama = wordCount.get(word);
                wordCount.put(word, jumlahLama + 1);
            } else {
                wordCount.put(word, 1);
            }
        }
        System.out.println(wordCount);
    }
}