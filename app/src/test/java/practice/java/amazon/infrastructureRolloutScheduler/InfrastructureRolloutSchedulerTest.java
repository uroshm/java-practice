package practice.java.amazon.infrastructureRolloutScheduler;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

// @Disabled("Scheduler implementation is in progress")
class InfrastructureRolloutSchedulerTest {

    @Test
    void returnsNineForMultiplePrerequisites() {
        int[] durations = { 3, 5, 4, 2 };

        int[][] dependencies = {
                { 2, 0 }, // Task 2 depends on Task 0
                { 3, 1 }, // Task 3 depends on Task 1
                { 3, 2 } // Task 3 depends on Task 2
        };

        assertEquals(9, new InfrastructureRolloutScheduler().earliestCompletionTime(durations, dependencies));
    }
}
