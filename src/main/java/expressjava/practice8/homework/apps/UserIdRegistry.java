package expressjava.practice8.homework.apps;

import java.util.HashSet;
import java.util.Set;

public class UserIdRegistry {

    private final Set<Integer> userIdRegistry = new HashSet<>();

    public void add(int id) {
        userIdRegistry.add(id);
    }

    public boolean contains(int id) {
        return userIdRegistry.contains(id);
    }

    public int getSize() {
        return userIdRegistry.size();
    }

    public static void main(String[] args) {
        UserIdRegistry userIdRegistry = new UserIdRegistry();

        userIdRegistry.add(101);
        userIdRegistry.add(202);
        userIdRegistry.add(101);

        System.out.println("Содержится ли id:101 в сете? " + userIdRegistry.contains(101)); // true
        System.out.println("Содержится ли id:900 в сете? " + userIdRegistry.contains(900)); // false

        System.out.println("Размер сета: " + userIdRegistry.getSize()); // 2
    }
}
