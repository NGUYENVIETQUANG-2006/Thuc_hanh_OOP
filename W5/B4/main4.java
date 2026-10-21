package B4;

import java.util.*;

class WordCounter {
    private Map<String, Integer> wordMap = new HashMap<>();

    public void analyze(String text) {
        wordMap.clear();
        String cleanText = text.toLowerCase().replaceAll("[^a-z0-9\\s]", "");

        String[] words = cleanText.split("\\s+");

        for (String word : words) {
            if (word.isEmpty()) continue;
            if (wordMap.containsKey(word)) {
                wordMap.put(word, wordMap.get(word) + 1);
            } else {
                wordMap.put(word, 1);
            }
        }
    }

    public void displayResult() {
        for (Map.Entry<String, Integer> entry : wordMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        String maxWord = null;
        int maxCount = 0;
        for (Map.Entry<String, Integer> entry : wordMap.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                maxWord = entry.getKey();
            }
        }

        if (maxWord != null) {
            System.out.println("\nTừ xuất hiện nhiều nhất: \"" + maxWord + "\" với " + maxCount + " lần.");
        }
    }
}

public class main4 {
    public static void main(String[] args) {
        String input = "Hello world. This is a java program. Hello java, hello world.";
        WordCounter counter = new WordCounter();
        counter.analyze(input);
        counter.displayResult();
    }
}
