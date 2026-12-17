package expressjava.practice8.training.collections;

import java.util.LinkedHashMap;

public class LinkedHashMapTasks {
    public static void main(String[] args) {
        task1();
        task2("Jane");
        task3();
    }

    public static void task1() {
        LinkedHashMap<String, String> map = new LinkedHashMap<>();
        for (int i = 0; i < 5; i++) {
            map.put("K" + i, "V" + i);
        }
        System.out.println(map);
    }

    public static void task2(String name) {
        LinkedHashMap<String, String> phoneBook = new LinkedHashMap<>();

        phoneBook.put("Viktor", "+1 800 555 0199");
        phoneBook.put("Mary", "+1 800 555 0239");
        phoneBook.put("Jane", "+1 800 555 0689");

        System.out.println(phoneBook.getOrDefault(name, "Contact not found."));
    }

    public static void task3() {
        LinkedHashMap<String, String> map = new LinkedHashMap<>();
        for (int i = 0; i < 11; i++) {
            putAndCheckForMapSize(map, "pageId" + i, "pageName" + i);
        }
        System.out.println(map);
    }

    public static void putAndCheckForMapSize(LinkedHashMap<String, String> map, String pageId, String pageName) {
        map.put(pageId, pageName);
        if (map.size() > 10) {
            map.pollFirstEntry();
        }
    }
}
