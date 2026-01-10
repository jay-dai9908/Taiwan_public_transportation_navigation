## 2024-05-23 - Regex Performance Trap
**Learning:** `Regex` instantiation in Kotlin/Java is expensive because it involves compiling the pattern. Doing this inside a loop or a frequent function call (like a comparator) causes significant performance degradation and memory churn.
**Action:** Always hoist `Regex` patterns to `companion object` constants or top-level properties when they are constant. Use `toRegex()` on a string constant if needed, but ensure it's done only once.
