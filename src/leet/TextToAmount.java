package leet;

import java.text.NumberFormat;
import java.util.Map;
import java.util.Scanner;

public class TextToAmount {

    private static void wordToNumber(String amount){
        long currentAmount = 0;
        long totalAmount = 0;
        boolean wrongNumber = false;

        Map<String, Integer> units = Map.ofEntries(
                Map.entry("zero", 0),
                Map.entry("one", 1),
                Map.entry("two", 2),
                Map.entry("three", 3),
                Map.entry("four", 4),
                Map.entry("five", 5),
                Map.entry("six", 6),
                Map.entry("seven", 7),
                Map.entry("eight", 8),
                Map.entry("nine", 9),
                Map.entry("ten", 10),
                Map.entry("eleven", 11),
                Map.entry("twelve", 12),
                Map.entry("thirteen", 13),
                Map.entry("fourteen", 14),
                Map.entry("fifteen", 15),
                Map.entry("sixteen", 16),
                Map.entry("seventeen", 17),
                Map.entry("eighteen", 18),
                Map.entry("nineteen", 19)
        );
        Map<String, Integer> tens = Map.ofEntries(
                Map.entry("twenty", 20),
                Map.entry("thirty", 30),
                Map.entry("forty", 40),
                Map.entry("fifty", 50),
                Map.entry("sixty", 60),
                Map.entry("seventy", 70),
                Map.entry("eighty", 80),
                Map.entry("ninety", 90)
        );
        Map<String, Integer> scales = Map.ofEntries(
                Map.entry("hundred", 100),
                Map.entry("thousand", 1000),
                Map.entry("lakh", 100000),
                Map.entry("million", 1000000),
                Map.entry("crore", 10000000),
                Map.entry("billion", 1000000000)
        );
        String[] words = amount.split("\\s+");
        for (String word : words){
            if(wrongNumber) break;

            if (units.containsKey(word)) {
                currentAmount += units.get(word);
            } else if (tens.containsKey(word)) {
                currentAmount += tens.get(word);
            } else if (word.equals("hundred")) {
                currentAmount *= 100;
            } else if (scales.containsKey(word)) {
                currentAmount *= scales.get(word);
                totalAmount += currentAmount;
                currentAmount = 0;
            }else{
                wrongNumber = true;
            }

        }
        if(!wrongNumber){
            totalAmount += currentAmount;
            System.out.println(NumberFormat.getInstance().format(totalAmount)+" INR");
        }
        else{
            System.out.println("Incorrect amount");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter amount in words");
        String amount = sc.nextLine();
        wordToNumber(amount.toLowerCase());
    }
}
