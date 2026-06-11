package com.scoreme.scheduler.algorithm;

import com.scoreme.scheduler.model.Instance;
import com.scoreme.scheduler.model.SchedulingResult;


public interface Scheduler {

   
    SchedulingResult schedule(Instance instance);

   
    String name();
}
