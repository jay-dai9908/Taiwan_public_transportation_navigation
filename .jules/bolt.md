## 2025-10-21 - [Hoisting Regex in Loops]
**Learning:** Instantiating `Regex` objects inside hot loops (like parsing thousands of coordinate pairs) causes significant allocation churn and compilation overhead. A Java benchmark showed a ~1.9x speedup by simply hoisting the `Pattern`/`Regex` to a static constant.
**Action:** Always inspect loops for object instantiations, especially `Regex`, `SimpleDateFormat` (not thread-safe, but expensive), or complex objects. Hoist them to `companion object` or static final fields.
