package expressjava.practice8.training.programs;

import java.util.LinkedList;
import java.util.Queue;

public class TasksQueue {
    private final Queue<String> tasks = new LinkedList<>();

    public void add(String taskName) {
        tasks.offer(taskName);
    }

    public void process() {
        if (tasks.isEmpty()) {
            System.out.println("There are no tasks left.");
            return;
        }
        System.out.println(tasks.poll());
    }

    public static void main(String[] args) {
        TasksQueue tasksQueue = new TasksQueue();

        tasksQueue.add("Task1: make lunch");
        tasksQueue.add("Task2: finish report");
        tasksQueue.add("Task3: order groceries");

        for (int i = 0; i < 4; i++) {
            tasksQueue.process();
        }
    }
}
