package com.scoreme.scheduler;

import com.scoreme.scheduler.algorithm.Scheduler;
import com.scoreme.scheduler.algorithm.YourScheduler;
import com.scoreme.scheduler.generator.InstanceGenerator;
import com.scoreme.scheduler.io.InstanceLoader;
import com.scoreme.scheduler.io.ResultWriter;
import com.scoreme.scheduler.model.Instance;
import com.scoreme.scheduler.model.SchedulingResult;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;


public final class Main {

    public static void main(String[] args) throws Exception {
        Map<String, String> opts = parseArgs(args);

        Instance instance;
        if (opts.containsKey("in")) {
            instance = InstanceLoader.load(Path.of(opts.get("in")));
        } else if (opts.containsKey("n") && opts.containsKey("K")) {
            int n = Integer.parseInt(opts.get("n"));
            int k = Integer.parseInt(opts.get("K"));
            double density = Double.parseDouble(opts.getOrDefault("density", "0.3"));
            long seed = Long.parseLong(opts.getOrDefault("seed", "42"));
            instance = InstanceGenerator.generate(n, k, density, seed);
        } else {
            System.err.println("Provide --in <file.json>  OR  --n <n> --K <K> [--density d] [--seed s]");
            System.exit(2);
            return;
        }

        Scheduler scheduler = new YourScheduler();

        long start = System.nanoTime();
        SchedulingResult result;
        try {
            result = scheduler.schedule(instance);
        } catch (UnsupportedOperationException e) {
            long ms = (System.nanoTime() - start) / 1_000_000;
            result = SchedulingResult.infeasible(ms, "Not implemented: " + e.getMessage());
        }

        String json = ResultWriter.toJson(result);
        if (opts.containsKey("out")) {
            ResultWriter.write(Path.of(opts.get("out")), result);
            System.err.println("Wrote " + opts.get("out"));
        }
        System.out.println(json);
    }

    private static Map<String, String> parseArgs(String[] args) {
        Map<String, String> opts = new HashMap<>();
        for (int i = 0; i < args.length; i++) {
            if (args[i].startsWith("--")) {
                String key = args[i].substring(2);
                String val = (i + 1 < args.length && !args[i + 1].startsWith("--")) ? args[++i] : "true";
                opts.put(key, val);
            }
        }
        return opts;
    }

    private Main() {
    }
}
