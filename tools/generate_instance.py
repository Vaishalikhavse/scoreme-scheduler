"""
Original instance generator from Section 5 of the brief, with a tiny JSON-dump
wrapper added so you can feed canonical instances into the Java program.

The generator function itself is COPIED VERBATIM from the brief and must NOT be
modified — the evaluator uses it (with held-out seeds) to produce graded
instances. Generate here in Python to guarantee seed-identical instances, then
solve the resulting JSON with the Java program.

    python tools/generate_instance.py --n 12 --K 4 --density 0.5 --seed 3 --out instance.json
    java -jar target/scoreme-scheduler.jar --in instance.json
"""
import argparse
import json
import random


# ---- provided generator (do not modify) -----------------------------------
def generate_instance(n, K, d=4, conflict_density=0.3, seed=42):
    """ Generate a random MSME Credit Pipeline Scheduling instance. """
    random.seed(seed)
    tasks = [f'T{i}' for i in range(n)]
    conflicts = [(i, j) for i in range(n) for j in range(i + 1, n)
                 if random.random() < conflict_density]
    cap = [32, 128, 8, 6.0]  # CPU, RAM, GPU, Network
    resources = [[random.uniform(1, cap[d] // (n // K + 1))
                  for d in range(4)] for _ in range(n)]
    capacities = [cap[:] for _ in range(K)]
    windows = [(lo := random.randint(0, K - 2),
                random.randint(lo + 1, K - 1)) for _ in range(n)]
    weights = [random.uniform(1, 10) for _ in range(n)]
    return dict(tasks=tasks, conflicts=conflicts,
                resources=resources, capacities=capacities,
                windows=windows, weights=weights, K=K)
# ---------------------------------------------------------------------------


def main():
    p = argparse.ArgumentParser()
    p.add_argument("--n", type=int, required=True)
    p.add_argument("--K", type=int, required=True)
    p.add_argument("--density", type=float, default=0.3)
    p.add_argument("--seed", type=int, default=42)
    p.add_argument("--out", type=str, default=None)
    a = p.parse_args()

    inst = generate_instance(a.n, a.K, conflict_density=a.density, seed=a.seed)
    # tuples -> lists so JSON is clean for the Java loader
    inst["conflicts"] = [list(e) for e in inst["conflicts"]]
    inst["windows"] = [list(w) for w in inst["windows"]]

    text = json.dumps(inst, indent=2)
    if a.out:
        with open(a.out, "w") as f:
            f.write(text)
        print(f"wrote {a.out}")
    else:
        print(text)


if __name__ == "__main__":
    main()
