package com.scoreme.scheduler.model;

import java.util.List;


public record Instance(
        List<String> tasks,
        List<int[]> conflicts,
        double[][] resources,
        double[][] capacities,
        int[][] windows,
        double[] weights,
        int K
) {
    
    public int n() {
        return tasks.size();
    }

   
    public int dimensions() {
        return 4;
    }

  
    public int windowLow(int task) {
        return windows[task][0];
    }

   
    public int windowHigh(int task) {
        return windows[task][1];
    }
}
