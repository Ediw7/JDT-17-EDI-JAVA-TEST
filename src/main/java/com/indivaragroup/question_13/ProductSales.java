package com.indivaragroup.question_13;

import java.util.HashMap;
import java.util.Map;

public class ProductSales {
    public static void main(String[] args) {
        Map<String, Integer> sales = new HashMap<>();
        sales.put("Laptop", 100);
        sales.put("Mouse", 20);

        String bestProduct = "";
        int topSales = -1;
        for (Map.Entry<String, Integer> entry : sales.entrySet()) {
            if (entry.getValue() > topSales) {
                topSales = entry.getValue();
                bestProduct = entry.getKey();
            }
        }

        System.out.println(bestProduct);
    }
}