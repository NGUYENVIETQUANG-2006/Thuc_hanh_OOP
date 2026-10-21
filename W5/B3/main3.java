package B3;

import java.util.*;

public class main3 {
    public static void analyzeText(String text) {
        String cleanText = text.toLowerCase().replaceAll("[^a-z0-9\\s]", "");

        String[] words = cleanText.split("\\s+");

        Map<String, Integer> wordMap = new HashMap<>();
        for (String word : words) {
            if (word.isEmpty()) continue;
            wordMap.put(word, wordMap.getOrDefault(word, 0) + 1);
        }

        String maxWord = "";
        int maxFreq = 0;
        List<String> uniqueWords = new ArrayList<>();

        for (Map.Entry<String, Integer> entry : wordMap.entrySet()) {
            if (entry.getValue() > maxFreq) {
                maxFreq = entry.getValue();
                maxWord = entry.getKey();
            }
            if (entry.getValue() == 1) {
                uniqueWords.add(entry.getKey());
            }
        }

        System.out.println("Tổng số từ riêng biệt: " + wordMap.size());
        System.out.println("Từ xuất hiện nhiều nhất: \"" + maxWord + "\" (" + maxFreq + " lần)");
        System.out.println("\nCác từ chỉ xuất hiện đúng 1 lần (Unique Words - " + uniqueWords.size() + " từ):");
        System.out.println(uniqueWords);
    }

    public static void main(String[] args) {
        String paragraph = "Data structures are fundamental concepts in computer science. " +
                        "A data structure provides a way of organizing, managing, and storing data efficiently. " +
                        "HashMap is a widely used data structure in Java for key-value pair mapping.";
        analyzeText(paragraph);
    }
}
