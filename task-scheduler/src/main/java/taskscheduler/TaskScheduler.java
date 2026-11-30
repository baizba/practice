package taskscheduler;

import java.util.Iterator;
import java.util.LinkedList;

public class TaskScheduler {

    private final LinkedList<Task> tasks = new LinkedList<>();

    public void schedule(Runnable task, long delayMillis) {
        tasks.add(new Task(task, delayMillis));
    }

    public void executePendingTasks() {
        long currentTimestamp = System.currentTimeMillis();
        Iterator<Task> iterator = tasks.iterator();

        while (iterator.hasNext()) {
            Task task = iterator.next();

            if (task.isDue(currentTimestamp)) {
                task.execute();
                iterator.remove();
            }
        }
    }
}