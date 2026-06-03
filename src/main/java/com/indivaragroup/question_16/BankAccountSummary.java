package com.indivaragroup.question_16;

public class BankAccountSummary {
    public static void main(String[] args) {
        int[] transactions = {1000, -200, 500};
        int lastSaldo = 0;

        for (int i = 0; i < transactions.length; i++) {
            lastSaldo = lastSaldo + transactions[i];
        }
        System.out.println(lastSaldo);
    }
}