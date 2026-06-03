package com.indivaragroup.question_11;

public class UniqueCharacterCounter {
    public static void main(String[] args) {
        String text = "programming";
        int uniqueNumber = 0;

        for (int i = 0; i < text.length(); i++){
            boolean isDuplicate = false;
            for (int j = 0; j < i; j++) {
                if (text.charAt(i) == text.charAt(j)) {
                    isDuplicate = true;
                    break;
                }
            }
            if (isDuplicate == false) {
                uniqueNumber++;
            }
        }
        System.out.println(uniqueNumber);
    }
}