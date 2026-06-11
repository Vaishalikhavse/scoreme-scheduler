# ScoreMe Credit-Pipeline Scheduler — starter skeleton

A Java 17 starter for the ScoreMe "Advanced Systems Design" assignment. It does
the **permitted boilerplate** for you and leaves the **assessed algorithmic
work** as clearly-marked stubs.

## What this skeleton gives you (permitted under the brief)

The assignment explicitly allows AI/library help for JSON I/O, data classes,
and the instance generator. This repo provides exactly those:

- `model/Instance`, `model/SchedulingResult` — data classes; `SchedulingResult`
  serialises to the **exact required output keys**: `assignment`, `penalty`,
  `runtime_ms`, `feasible`, `violation_reason`.
- `io/InstanceLoader`, `io/ResultWriter` — JSON parsing and writing (Jackson).
- `generator/InstanceGenerator` — Java port of the provided generator
  (see seed caveat below).
- `tools/generate_instance.py` — the **original, unmodified** Python generator
  with a JSON-dump wrapper.
- `Main` — CLI wiring matching the brief's `run.py`-style flags.
- `algorithm/Penalty#base` — the **given** `P_base(σ) = Σ w(t_i)·σ(t_i)`.

## What is left to YOU (assessed — and viva-tested)

These are stubbed and throw `UnsupportedOperationException` on purpose:

- `algorithm/YourScheduler#schedule` — the scheduling loop, conflict
  resolution, resource repacking, and any neighbourhood/local search.
  *(Task 5 forbids AI from writing these; the viva makes you trace and defend them.)*
- `algorithm/Penalty#extendedPenalty` — your penalty extension (**Task 2**).
- `SchedulerTest` — the four required edge-case tests (**Task 5**), as disabled stubs.

And of course the written/proof deliverables are entirely yours:
NP-hardness reduction (Task 1), algorithm design + rejected alternatives
(Task 3), approximation/feasibility proofs (Task 4), benchmarking writeup
(Task 6), and the design journal (Task 7).

Why it's stubbed and not solved: the assignment's whole enforcement model is the
20-minute Viva Voce, where you trace your algorithm by hand on a fresh instance
and explain any line an examiner points at, with a **zero for the entire
assignment** if you can't. Code you didn't design can't survive that. The marks
live in the parts left for you.

## Seed-compatibility caveat (read this)

`java.util.Random` ≠ Python's `random`. The same seed produces **different**
instances in each. The evaluator uses the Python generator with held-out seeds.
So for anything you'll be graded against, generate in Python and feed the JSON
to the Java program:

```bash
python tools/generate_instance.py --n 12 --K 4 --density 0.5 --seed 3 --out instance.json
java -jar target/scoreme-scheduler.jar --in instance.json
```

The Java generator is fine for quick local experiments only.

## Build & run

```bash
mvn -q package                 # builds target/scoreme-scheduler.jar (first build needs internet)
mvn -q test                    # runs the (currently disabled) tests

# Solve a JSON instance:
java -jar target/scoreme-scheduler.jar --in instance.json --out result.json

# Generate (Java RNG) and solve:
java -jar target/scoreme-scheduler.jar --n 12 --K 4 --density 0.5 --seed 3
```

Until you implement `YourScheduler`, runs report the unimplemented core in
`violation_reason` — that's expected.

## A note on the language and framework

The brief defaults to **Python 3.10+**; Java is accepted only "with prior
written approval from the assignment coordinator," so confirm that before
committing to Java. Spring Boot would be overkill here — this is a CLI program
that reads one JSON file and writes one JSON result — so this skeleton is plain
Java. If you do want a Spring Boot wrapper later, the model/IO/algorithm classes
drop straight in.

## Suggested order of work

1. Understand the problem: it fuses graph colouring (F1), multi-dimensional bin
   packing (F2), and interval scheduling (F3). That framing drives Tasks 1 & 3.
2. Pick and justify an approach (Task 3); name it; list two rejected alternatives.
3. Implement it in `YourScheduler`; design your penalty in `Penalty`.
4. Write the four edge-case tests; benchmark (Task 6).
5. Write the proofs and journal in your own words.

If you'd like, I'm happy to walk through any of the *concepts* — how the
NP-hardness reduction works, how DSATUR vs. simulated annealing vs. tabu would
behave on this structure — so you can design and defend the core yourself.
