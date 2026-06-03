package com.indivaragroup.question_10;

public class BalancedBrackets {
    public static void main(String[] args) {
        String s = "({[]})";
        boolean isValid = true;
        char[] brackets = new char[s.length()];
        int top = -1;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(' || c == '{' || c == '[') {
                top++;
                brackets[top] = c;
            }
            else if (c == ')' || c == '}' || c == ']') {
                if (top == -1) {
                    isValid = false;
                    break;
                }
                char bracketsTop = brackets[top];

                if ((c == ')' && bracketsTop == '(') ||
                        (c == '}' && bracketsTop == '{') ||
                        (c == ']' && bracketsTop == '[')) {

                    top--;
                } else {
                    isValid = false;
                    break;
                }
            }
        }
        if (top != -1) {
            isValid = false;
        }

        System.out.println(isValid);
    }
}