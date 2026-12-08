package taskscheduler;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

class TaskSchedulerTest {

    @Test
    void test_manual() {
        ArrayList<String> schedulerResults = new ArrayList<>(10);

        //prepare 3 tasks with delays
        TaskScheduler scheduler = new TaskScheduler();
        scheduler.schedule(() -> schedulerResults.add("Running Task 1"), 800);
        scheduler.schedule(() -> schedulerResults.add("Running Task 2"), 500);
        scheduler.schedule(() -> schedulerResults.add("Running Task 3"), 300);

        // after 400 ms only 1 Task 3 should run
        sleep(400);
        scheduler.executePendingTasks();

        Assertions.assertEquals(1, schedulerResults.size());
        Assertions.assertEquals(
                List.of("Running Task 3"),
                schedulerResults
        );

        //after another 500 ms only 1 Task 2 should run
        sleep(500);
        scheduler.executePendingTasks();

        Assertions.assertEquals(
                List.of("Running Task 3", "Running Task 2", "Running Task 1"),
                schedulerResults
        );

        //this should do nothing as the tasks are already executed
        schedulerResults.clear();
        sleep(1000);
        scheduler.executePendingTasks();

        Assertions.assertEquals(0, schedulerResults.size());
    }

    @Test
    void test_auto() {
        ArrayList<String> schedulerResults = new ArrayList<>(10);

        //prepare 3 tasks with delays
        TaskScheduler scheduler = new TaskScheduler();
        scheduler.schedule(() -> schedulerResults.add("Running Task 1"), 800);
        scheduler.schedule(() -> schedulerResults.add("Running Task 2"), 500);
        scheduler.schedule(() -> schedulerResults.add("Running Task 3"), 300);

        // after 400 ms only 1 Task 3 should run
        scheduler.start();
        sleep(400);

        Assertions.assertEquals(1, schedulerResults.size());
        Assertions.assertEquals(
                List.of("Running Task 3"),
                schedulerResults
        );

        //after another 500 ms only 1 Task 2 should run
        sleep(500);

        Assertions.assertEquals(
                List.of("Running Task 3", "Running Task 2", "Running Task 1"),
                schedulerResults
        );

        //this should do nothing as the tasks are already executed
        schedulerResults.clear();
        sleep(1000);

        Assertions.assertEquals(0, schedulerResults.size());

        scheduler.stop();
    }

    @Test
    void test_scheduling() {
        ArrayList<String> schedulerResults = new ArrayList<>(10);

        //prepare 3 tasks with delays
        TaskScheduler scheduler = new TaskScheduler();
        scheduler.schedule(() -> schedulerResults.add("Task delayed 10s"), 10_000);

        scheduler.start();

        sleep(1_000);

        scheduler.schedule(() -> schedulerResults.add("Task delayed 500ms"), 500);

        sleep(1_000);

        Assertions.assertEquals(1, schedulerResults.size());
        Assertions.assertEquals(
                List.of("Task delayed 500ms"),
                schedulerResults
        );
    }


    private void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}