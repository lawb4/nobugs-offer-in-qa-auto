package expressjava.practice8.training.programs;

import java.util.HashMap;
import java.util.Map;

public class Dictionary {
    private final Map<String, Integer> wordCounts = new HashMap<>();

    public void add(String word) {
        if (word.isBlank()) {
            return;
        }
        int wordCount = wordCounts.getOrDefault(word, 0);
        wordCounts.put(word, wordCount + 1);
    }

    public void print() {
        for (Map.Entry<String, Integer> entry : wordCounts.entrySet()) {
            System.out.println(entry.getKey() + ":" + entry.getValue());
        }
        System.out.println("Total distinct words: " + wordCounts.size());
    }

    public static void main(String[] args) {
        Dictionary dictionary = new Dictionary();

        String input = " cat dog cat";
        String[] words = input.split("\\s+");

        for (String word : words) {
            dictionary.add(word);
        }
        dictionary.print();
    }
}
