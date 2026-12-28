package expressjava.practice8.homework.apps;

import java.util.Deque;
import java.util.LinkedList;

public class UserActivityLog {
    private final Deque<String> undoStack = new LinkedList<>();
    private final Deque<String> redoStack = new LinkedList<>();

    public void add(String action) {
        undoStack.offerFirst(action);
        redoStack.clear();
    }

    public void undo() {
        if (undoStack.isEmpty()) {
            return;
        }

        String undoneAction = undoStack.pollFirst();
        redoStack.offerFirst(undoneAction);
    }

    public void redo() {
        if (redoStack.isEmpty()) {
            return;
        }

        String redoneAction = redoStack.pollFirst();
        undoStack.offerFirst(redoneAction);
    }

    public static void main(String[] args) {
        System.out.println("Успешный сценарий с redo():");

        UserActivityLog userActivityLog = new UserActivityLog();

        userActivityLog.add("A"); // undoStack: [A] ; redoStack: []
        userActivityLog.add("B"); // undoStack: [B, A] ; redoStack: []
        userActivityLog.undo(); // undoStack: [A] ; redoStack: [B]
        userActivityLog.redo(); // undoStack: [B, A] ; redoStack: []

        System.out.println("undoStack: " + userActivityLog.undoStack); // undoStack: [B, A]
        System.out.println("redoStack: " + userActivityLog.redoStack); // redoStack: []

        System.out.println("Сценарий с невозможностью повтора после добавления нового действия:");

        userActivityLog = new UserActivityLog();

        userActivityLog.add("A"); // undoStack: [A] ; redoStack: []
        userActivityLog.add("B"); // undoStack: [B, A] ; redoStack: []
        userActivityLog.undo(); // undoStack: [A] ; redoStack: [B]

        userActivityLog.add("C"); // undoStack: [C, A] ; redoStack: []
        userActivityLog.redo(); // undoStack: [C, A] ; redoStack: []

        System.out.println("undoStack: " + userActivityLog.undoStack); // undoStack: [C, A]
        System.out.println("redoStack: " + userActivityLog.redoStack); // redoStack: []
    }
}
