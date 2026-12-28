package expressjava.practice8.homework.apps;

import java.util.LinkedList;
import java.util.Queue;

public class TasksQueue {
    private final Queue<String> tasks = new LinkedList<>();

    public void add(String taskName) {
        tasks.offer(taskName);
    }

    public void process() {
        while (!tasks.isEmpty()) {
            System.out.println(tasks.poll());
        }
        System.out.println("Очередь задач пуста.");
    }

    public static void main(String[] args) {
        TasksQueue tasksQueue = new TasksQueue();

        tasksQueue.add("Task 1: Приготовить завтрак");
        tasksQueue.add("Task 2: Приготовить обед");
        tasksQueue.add("Task 3: Приготовить ужин");

        tasksQueue.process();
    }
}
