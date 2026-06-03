package com.indivaragroup.question_4;

public class PasswordStrengthChecker {
    public static void main(String[] args) {
        String input = "Java2025";
        boolean isStrong;
        boolean hasLower = false;
        boolean hasUpper = false;
        boolean hasDigit = false;

        int n = input.length();

        for (char i : input.toCharArray()) {
            if (Character.isLowerCase(i))
                hasLower = true;
            if (Character.isUpperCase(i))
                hasUpper = true;
            if (Character.isDigit(i))
                hasDigit = true;

        }
        if (hasDigit && hasLower && hasUpper && (n >= 8)) {
            isStrong = true;
        } else{
            isStrong = false;
        }
        System.out.println(isStrong);

    }
}
