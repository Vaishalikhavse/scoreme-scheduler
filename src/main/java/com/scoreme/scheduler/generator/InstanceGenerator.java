package com.scoreme.scheduler.generator;

import com.scoreme.scheduler.model.Instance;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public final class InstanceGenerator {

    private static final double[] CAP = {32, 128, 8, 6.0}; // CPU, RAM, GPU, Network

    private InstanceGenerator() {
    }

    public static Instance generate(int n, int K, double conflictDensity, long seed) {
        Random rng = new Random(seed);

        List<String> tasks = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            tasks.add("T" + i);
        }

        List<int[]> conflicts = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (rng.nextDouble() < conflictDensity) {
                    conflicts.add(new int[]{i, j});
                }
            }
        }

        // Mirrors: random.uniform(1, cap[d] // (n//K + 1))
        int divisor = (n / K) + 1;
        double[][] resources = new double[n][4];
        for (int t = 0; t < n; t++) {
            for (int d = 0; d < 4; d++) {
                double upper = Math.floor(CAP[d] / divisor); // matches Python // (floor) division
                resources[t][d] = uniform(rng, 1, upper);
            }
        }

        double[][] capacities = new double[K][];
        for (int s = 0; s < K; s++) {
            capacities[s] = CAP.clone();
        }

        int[][] windows = new int[n][2];
        for (int t = 0; t < n; t++) {
            int lo = randInt(rng, 0, K - 2);
            int hi = randInt(rng, lo + 1, K - 1);
            windows[t][0] = lo;
            windows[t][1] = hi;
        }

        double[] weights = new double[n];
        for (int t = 0; t < n; t++) {
            weights[t] = uniform(rng, 1, 10);
        }

        return new Instance(tasks, conflicts, resources, capacities, windows, weights, K);
    }

    private static double uniform(Random rng, double lo, double hi) {
        return lo + (hi - lo) * rng.nextDouble();
    }

    /** Inclusive integer in [lo, hi], matching Python's random.randint. */
    private static int randInt(Random rng, int lo, int hi) {
        return lo + rng.nextInt(hi - lo + 1);
    }
}
