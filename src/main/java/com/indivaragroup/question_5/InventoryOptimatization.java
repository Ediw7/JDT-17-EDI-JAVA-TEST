package com.indivaragroup.question_5;

import java.util.Arrays;

public class InventoryOptimatization {
    public static void main(String[] args) {
        int[] stock = {5, 4, 3};
        int k = 4;
        for (int i = 0; i < k; i++) {
            Arrays.sort(stock);
            int indexTerakhir = stock.length - 1;
            stock[indexTerakhir] = stock[indexTerakhir] - 1;
        }

        int totalSisa = 0;
        for (int s : stock) {
            totalSisa = totalSisa + s;
        }
        Arrays.sort(stock);
        String bentukArray = Arrays.toString(stock);
        System.out.println(bentukArray + " = " + totalSisa);

    }
}