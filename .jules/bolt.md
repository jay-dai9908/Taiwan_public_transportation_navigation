## 2026-01-24 - [Regex Instantiation in Loops]
**Learning:** Instantiating `Regex` (or `Pattern.compile`) inside a tight loop (e.g., parsing 1000+ coordinates) is a significant performance bottleneck (5x slowdown in benchmarks).
**Action:** Always hoist `Regex` instantiation to a `companion object` or static constant when used in hot paths.
