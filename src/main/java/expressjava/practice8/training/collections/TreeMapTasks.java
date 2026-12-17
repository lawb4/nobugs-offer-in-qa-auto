package expressjava.practice8.training.collections;

import java.util.TreeMap;

public class TreeMapTasks {
    public static void main(String[] args) {
        task1();
        task2();
        task3();
    }

    public static void task1() {
        TreeMap<String, Integer> map = new TreeMap<>();
        map.put("Name2", 2);
        map.put("Name5", 5);
        map.put("Name1", 1);
        map.put("Name4", 4);
        map.put("Name3", 3);
        System.out.println(map);
    }

    public static void task2() {
        TreeMap<Integer, Integer> map = new TreeMap<>();
        for (int i = 0; i < 10; i++) {
            map.put(i, i + i);
        }
        System.out.printf("Min key: %d.\nMax key: %d.\n", map.firstKey(), map.lastKey());
    }

    public static void task3() {
        TreeMap<String, String> staff = new TreeMap<>();
        staff.put("ID002", "Ivan");
        staff.put("ID015", "Viktor");
        staff.put("ID020", "Mary");
        System.out.println(staff.higherKey("ID004"));
    }
}
