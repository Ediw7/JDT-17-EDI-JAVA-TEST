package com.indivaragroup.question_7;

public class MostFrequentWord {
    public static void main(String[] args) {
        String sentence = "Java Python Java";
        String[] words = sentence.split(" ");

        int mostFreqeuent = 0;
        String mostWord = "";

        for (int i = 0; i < words.length; i++) {
            int currentAmount = 0;
            for (int j = 0; j < words.length; j++) {
                if (words[i].equals(words[j])) {
                    currentAmount++;
                }
            }
            if (currentAmount > mostFreqeuent) {
                mostFreqeuent = currentAmount;
                mostWord = words[i];
            }
        }
        System.out.println(mostWord);
    }
}