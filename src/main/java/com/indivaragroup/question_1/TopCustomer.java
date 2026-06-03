package com.indivaragroup.question_1;

public class TopCustomer {
    public static void main(String[] args) {
        String[] purchases = {"Andi","Budi","Andi","Caca","Andi"};
        int n = purchases.length;
        int maxCount = 0;
        String topName = "";

        for (int i = 0; i < n; i++){
            int count = 0;
            for (int j = 0; j < n; j++){
                if (purchases[i] == purchases[j]){
                    count++;
                }
            }
            if (count > maxCount){
                maxCount = count;
                topName = purchases[i];
            }
        }
        System.out.println(topName);
    }
}
