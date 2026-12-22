package expressjava.practice8.homework.apps;

import java.util.HashMap;
import java.util.Map;

public class UniqueWords {
    private Map<String, Integer> wordCounts = new HashMap<>();

    public void add(String word) {
        int wordCount = wordCounts.getOrDefault(word, 0);
        wordCounts.put(word, wordCount + 1);
    }

    public void print() {
        for (Map.Entry<String, Integer> entry : wordCounts.entrySet()) {
            System.out.println(entry.getKey() + ":" + entry.getValue());
        }
    }

    public static void main(String[] args) {
        UniqueWords uniqueWords = new UniqueWords();

        String text = "один два один";
        String[] words = text.split("\\s+");

        for (String word : words) {
            uniqueWords.add(word);
        }
        uniqueWords.print();
    }
}
