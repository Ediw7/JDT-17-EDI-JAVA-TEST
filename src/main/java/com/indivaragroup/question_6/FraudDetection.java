package com.indivaragroup.question_6;

public class FraudDetection {
    public static void main(String[] args) {
        int[] transactions = {100, 200, 150, 1000};
        double total = 0;
        for (int t : transactions) {
            total = total + t;
        }
        double average = total / transactions.length;
        double fraudLimit = average * 2;

        int totalFraud = 0;
        for (int t : transactions) {
            if (t > fraudLimit) {
                totalFraud++;
            }
        }
        System.out.println(totalFraud);
    }
}