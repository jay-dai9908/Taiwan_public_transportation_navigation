## 2026-01-26 - Hoisting Regex in Loops
**Learning:** Instantiating `Regex` inside a tight loop (like parsing geometry coordinates) is a significant performance bottleneck because it recompiles the pattern on every iteration. Benchmarks showed a 2.15x speedup by hoisting the Regex to a static constant.
**Action:** Always check for `Regex` or `Pattern.compile` inside loops, especially when parsing large datasets or geometry strings. Hoist them to `companion object` or static final fields.
