package com.indivaragroup.question_12;

public class EmployeeBonus {
    public static void main(String[] args) {
        int score = 90;
        int years = 5;
        int bonus = 0;

        if (score >= 90) {
            if (years >= 5) {
                bonus = 10000000;
            } else {
                bonus = 7000000;
            }
        } else if (score >= 80 && score <= 89) {
            if (years >= 5) {
                bonus = 5000000;
            } else {
                bonus = 3000000;
            }
        } else {
            bonus = 1000000;
        }
        System.out.println(bonus);
    }
}