# Multithreaded Sorting
## Compile & Run

```bash
# From project root
mkdir -p out
javac -d out src/sorter/*.java src/benchmark/*.java src/Main.java
java -cp out Main
```

## Design Decisions

| Concern | Decision                                                                               |
|---|----------------------------------------------------------------------------------------|
| Algorithm | Merge sort : O(n log n), stable, naturally parallelisable                              |
| Thread count | `Runtime.availableProcessors()` : adapts to any machine                                |
| Correctness | Every result verified with `assertSorted()` before recording time                      |
| Timing | `System.nanoTime()` averaged over 3 measured runs after 2 warmup runs                  |
| Thread safety | Each sorting thread owns a disjoint segment; merge thread runs after `join()` barriers |
