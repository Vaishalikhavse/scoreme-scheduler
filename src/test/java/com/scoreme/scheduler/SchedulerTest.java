package com.scoreme.scheduler;

import com.scoreme.scheduler.algorithm.Scheduler;
import com.scoreme.scheduler.algorithm.YourScheduler;
import com.scoreme.scheduler.model.Instance;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.List;

/**
 * Unit-test SKELETON for the four edge cases Task 5 requires:
 *   - all-conflict graph (chromatic number > K)
 *   - zero-capacity slot
 *   - tight SLA windows
 *   - single-task instance
 *
 * The tests are intentionally @Disabled and unfinished: writing them is part of
 * Task 5, and they only become meaningful once YourScheduler is implemented.
 * Each test builds (or should build) a hand-crafted instance and asserts the
 * expected feasibility / infeasibility outcome.
 *
 * Helper builders below construct small instances directly (no RNG) so the
 * expected outcome is known by construction.
 */
class SchedulerTest {

    private final Scheduler scheduler = new YourScheduler();

    @Test
    @Disabled("Implement once YourScheduler is written.")
    void allConflictGraphExceedingK_isInfeasible() {
        // Build n mutually-conflicting tasks with K < n slots.
        // Expected: feasible == false, with a conflict-related violation reason.
        // TODO: construct instance, run scheduler, assert result.
    }

    @Test
    @Disabled("Implement once YourScheduler is written.")
    void zeroCapacitySlot_isHandled() {
        // A slot with all-zero capacity cannot hold any task with positive demand.
        // Expected: tasks route around it, or infeasibility is reported correctly.
        // TODO.
    }

    @Test
    @Disabled("Implement once YourScheduler is written.")
    void tightSlaWindows_areRespected() {
        // Windows pinned so each task has exactly one legal slot.
        // Expected: assignment matches the forced slots, or infeasibility if they collide.
        // TODO.
    }

    @Test
    @Disabled("Implement once YourScheduler is written.")
    void singleTask_isTrivial() {
        // n = 1: the lone task lands in any slot inside its window.
        // Expected: feasible == true.
        // TODO.
    }

    // --- tiny hand-built instance helper (no RNG) ---------------------------

    @SuppressWarnings("unused")
    private static Instance instance(int n, int k,
                                     List<int[]> conflicts,
                                     double[][] resources,
                                     double[][] capacities,
                                     int[][] windows,
                                     double[] weights) {
        java.util.List<String> tasks = new java.util.ArrayList<>();
        for (int i = 0; i < n; i++) {
            tasks.add("T" + i);
        }
        return new Instance(tasks, conflicts, resources, capacities, windows, weights, k);
    }
}
