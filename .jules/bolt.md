## 2024-05-22 - Regex Instantiation in Loops
**Learning:** Instantiating `Regex` inside a loop (especially for parsing geometry with thousands of points) causes significant overhead due to repeated compilation. Benchmarks showed a ~2.4x speedup (1537ms vs 634ms for 5000 iterations) by hoisting the `Regex` to a static constant.
**Action:** Always hoist `Regex` patterns to `companion object` or top-level constants when used in hot paths or loops.
