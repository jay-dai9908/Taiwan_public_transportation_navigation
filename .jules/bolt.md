## 2024-05-23 - Regex Compilation in Loops
**Learning:** Instantiating `Regex` objects inside hot loops (like parsing geometry strings) or frequently called comparators (sorting) causes significant performance overhead due to repeated pattern compilation.
**Action:** Always hoist `Regex` instantiation to a `companion object` or top-level `val` constant. Benchmarking showed a ~3.6x speedup for geometry parsing when this change was applied.
