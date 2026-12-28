package expressjava.practice8.homework.apps;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

public class UniqueWords {
    private final Map<String, Integer> wordCounts = new HashMap<>();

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

        String processedText = text.toLowerCase().trim();

        if (processedText.isEmpty()) {
            System.out.println("Текст пуст");
            return;
        }

        String[] words = processedText.split("\\s+");

        for (String word : words) {
            uniqueWords.add(word);
        }

        System.out.println("Уникальные слова и их количество:");
        uniqueWords.print();

        System.out.printf("Общее количество слов: %s", new HashSet<>(List.of(words)).size());
    }
}
