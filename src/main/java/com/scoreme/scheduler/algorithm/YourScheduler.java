package com.scoreme.scheduler.algorithm;

import com.scoreme.scheduler.model.Instance;
import com.scoreme.scheduler.model.SchedulingResult;



public final class YourScheduler implements Scheduler {

    @Override
    public SchedulingResult schedule(Instance instance) {
        // TODO (Tasks 3 & 5): implement YOUR algorithm here.
        //
        // Replace this exception with your construction + (optional) local search,
        // feasibility detection, penalty scoring, and result packaging.
        throw new UnsupportedOperationException(
                "Unimplemented: this is the assessed algorithm (Tasks 3 & 5). " +
                "Design it yourself, implement it here, and make sure you can " +
                "trace and defend it in the viva.");
    }

    @Override
    public String name() {
        // TODO (Task 3): give your algorithm a defensible name, e.g.
        // "Priority-Weighted DSATUR + Resource Repack". Rename the class to match.
        return "YourScheduler (unimplemented)";
    }
}
