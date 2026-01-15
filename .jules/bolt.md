## 2026-01-15 - [Regex Instantiation in Loops]
**Learning:** Instantiating `Regex` objects inside tight loops (like coordinate parsing in `RouteStopsViewModel`) causes significant performance overhead (~6x slower in benchmarks) due to repeated pattern compilation.
**Action:** Always hoist `Regex` instantiation to `companion object` constants or top-level properties when used in critical paths or loops.
