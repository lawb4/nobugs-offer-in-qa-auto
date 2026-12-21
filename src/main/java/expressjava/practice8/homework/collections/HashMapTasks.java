package expressjava.practice8.homework.collections;

import java.util.HashMap;
import java.util.Map;

public class HashMapTasks {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();

        task1(map);
        task2(map, "Viktor"); //true
        task2(map, "Yegor"); //false
        task3(map);
    }

    public static void task1(HashMap<String, Integer> map) {
        map.put("Ivan", 25);
        map.put("Mary", 34);
        map.put("Viktor", 15);
        map.put("Jake", 7);
        map.put("Alex", 11);
        System.out.println(map);
    }

    public static void task2(HashMap<String, Integer> map, String name) {
        System.out.println(map.containsKey(name));
    }

    public static void task3(HashMap<String, Integer> map) {
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() < 18) {
                System.out.println(entry);
            }
        }
    }
}
