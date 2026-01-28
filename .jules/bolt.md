## 2024-05-22 - Hoisting Regex Instantiation in Kotlin
**Learning:** Instantiating `Regex("\\s+")` inside a loop in Kotlin (which delegates to Java's `Pattern.compile`) is extremely expensive. In `RouteStopsViewModel`, this caused significant overhead when parsing large LINESTRINGs. Hoisting it to a `companion object` constant resulted in a ~3.7x speedup.
**Action:** Always inspect loops for Regex instantiations. Use `companion object` or top-level `val` for constant patterns.
