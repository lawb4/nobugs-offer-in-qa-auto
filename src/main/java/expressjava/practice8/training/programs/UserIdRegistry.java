package expressjava.practice8.training.programs;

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

        System.out.println(userIdRegistry.contains(101)); //true
        System.out.println(userIdRegistry.contains(999)); //false

        System.out.println(userIdRegistry.getSize()); //2
    }
}
