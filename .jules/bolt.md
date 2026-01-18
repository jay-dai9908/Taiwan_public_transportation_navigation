## 2024-05-22 - Regex Compilation Overhead
**Learning:** Instantiating `Regex` inside a loop in Kotlin (e.g. `split(Regex("\\s+"))`) forces pattern recompilation on every iteration. In `RouteStopsViewModel`, this happened for every coordinate pair in a route shape. A standalone benchmark showed a ~6.4x performance difference when hoisting the Regex to a companion object.
**Action:** Always inspect `split` and other regex operations inside loops. Hoist the `Regex` instance to a `companion object` or top-level val.
