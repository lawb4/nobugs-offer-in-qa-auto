package expressjava.practice8.homework.collections;

import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

public class TreeMapTasks {
    public static void main(String[] args) {
        task1();
        task2();
        task3();
    }

    public static void task1() {
        Map<String, Integer> map = new TreeMap<>();
        map.put("K2", 2);
        map.put("K1", 1);
        map.put("K3", 3);
        map.put("K5", 5);
        map.put("K4", 4);
        System.out.println(map);
    }

    public static void task2() {
        NavigableMap<Integer, Integer> map = new TreeMap<>();

        for (int i = 0; i < 5; i++) {
            map.put(i, i + 1);
        }

        System.out.println(map);
        System.out.printf("Минимальный ключ: %d\nМаксимальный ключ: %d\n",
                map.firstKey(), map.lastKey());
    }

    public static void task3() {
        NavigableMap<Integer, String> staff = new TreeMap<>();

        staff.put(100101, "Ivan");
        staff.put(100152, "Viktor");
        staff.put(100209, "Mary");

        int target = 100139;
        System.out.printf("Ближайшее большее ID для ID:%d — это ID:%d",
                target,
                staff.higherKey(target));
    }
}
