## 2025-11-04 - [Performance Critical Path: Regex in Loops]
**Learning:** Instantiating `Regex` inside tight loops (like parsing geometry strings with thousands of points) causes significant object creation overhead and performance degradation (observed ~2x slowdown).
**Action:** Always hoist `Regex` patterns to `companion object` constants when used in performance-critical paths or loops to reuse the compiled pattern.
