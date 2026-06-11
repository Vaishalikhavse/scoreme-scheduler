package com.scoreme.scheduler.algorithm;

import com.scoreme.scheduler.model.Instance;

import java.util.Map;


public final class Penalty {

    private Penalty() {
    }

   
    public static double base(Instance instance, int[] assignment) {
        double total = 0.0;
        for (int i = 0; i < instance.n(); i++) {
            total += instance.weights()[i] * assignment[i];
        }
        return total;
    }

  
    public static double base(Instance instance, Map<String, Integer> assignment) {
        double total = 0.0;
        for (int i = 0; i < instance.n(); i++) {
            Integer slot = assignment.get(instance.tasks().get(i));
            if (slot != null) {
                total += instance.weights()[i] * slot;
            }
        }
        return total;
    }

   
    public static double extendedPenalty(Instance instance, int[] assignment) {
        throw new UnsupportedOperationException(
                "Task 2: design and implement your extended penalty P(σ). " +
                "This is assessed work and is intentionally left for you.");
    }
}
