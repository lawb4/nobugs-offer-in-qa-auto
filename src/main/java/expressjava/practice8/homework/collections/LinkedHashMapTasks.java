package expressjava.practice8.homework.collections;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.SequencedMap;

public class LinkedHashMapTasks {
    public static void main(String[] args) {
        task1();
        System.out.println(task2("Ivan123"));
        task3();
    }

    public static void task1() {
        Map<String, Integer> map = new LinkedHashMap<>();
        for (int i = 0; i < 5; i++) {
            map.put("K" + i, i);
        }
        System.out.println(map);
    }

    public static String task2(String contact) {
        Map<String, String> phoneBook = new LinkedHashMap<>();

        phoneBook.put("Ivan", "+8 029 132 56 78");
        phoneBook.put("Mary", "+8 025 532 56 89");
        phoneBook.put("Jane", "+8 023 456 56 00");

        return phoneBook.getOrDefault(contact, "Контакт не найден.");
    }

    public static void task3() {
        SequencedMap<String, String> map = new LinkedHashMap<>();
        for (int i = 0; i < 11; i++) {
            putAndCheckMapSize(map, "K" + i, "V" + i);
        }
        System.out.println(map);
    }

    public static void putAndCheckMapSize(
            SequencedMap<String, String> map, String key, String value) {
        map.put(key, value);
        if (map.size() > 10) {
            map.pollFirstEntry();
        }
    }
}
