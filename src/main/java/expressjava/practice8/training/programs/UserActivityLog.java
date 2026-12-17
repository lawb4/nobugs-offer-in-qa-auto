package expressjava.practice8.training.programs;

import java.util.Deque;
import java.util.LinkedList;

public class UserActivityLog {
    private final Deque<String> undoStack = new LinkedList<>();
    private final Deque<String> redoStack = new LinkedList<>();

    public void add(String action) {
        undoStack.offerFirst(action); // record a new action
        redoStack.clear(); // actions from redo stack are expired
    }

    public void undo() {
        if (undoStack.isEmpty()) {
            return;
        }
        String undoneAction = undoStack.pollFirst(); // remove the latest applied action
        redoStack.offerFirst(undoneAction); // make the action available to redo next
    }

    public void redo() {
        if (redoStack.isEmpty()) {
            return;
        }
        String redoneAction = redoStack.pollFirst(); // take the top action
        undoStack.offerFirst(redoneAction); // move the taken action to the top of undo stack
    }

    public static void main(String[] args) {
        UserActivityLog userActivityLog = new UserActivityLog();
        userActivityLog.add("A");
        userActivityLog.add("B");
        userActivityLog.undo();
        userActivityLog.add("C");
        userActivityLog.redo();
        System.out.println("undoStack: " + userActivityLog.undoStack);
        System.out.println("redoStack: " + userActivityLog.redoStack);
    }
}
