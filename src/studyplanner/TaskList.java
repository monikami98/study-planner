package studyplanner;

import java.util.ArrayList;
import java.util.List;

public class TaskList {
    private final List<Task> tasks = new ArrayList<>();

    public void add(String title) {
        tasks.add(new Task(title));
    }

    public boolean markDone(int number) {
        if (number < 1 || number > tasks.size()) {
            return false;
        }
        tasks.get(number - 1).markDone();
        return true;
    }

    public List<Task> all() {
        return tasks;
    }
}
