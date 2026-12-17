package expressjava.practice8.training.collections;

import java.util.HashMap;
import java.util.Map;

public class HashMapTasks {
    public static void main(String[] args) {

        HashMap<String, Integer> map = new HashMap<>();
        map.put("Ivan", 25);
        map.put("Viktor", 22);
        map.put("Alex", 21);
        map.put("Jake", 12);
        map.put("Jannet", 7);

        task1(map);
        task2(map, "Jake"); //true
        task2(map, "Ben"); //false
        task3(map);

    }

    public static void task1(HashMap<String, Integer> map) {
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
