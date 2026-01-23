## 2026-01-23 - Repeated Regex Compilation in Loop
**Learning:** `RouteStopsViewModel` was re-compiling `Regex("\\s+")` for every coordinate pair in a `LINESTRING`. For a route with 1000 points, this means 1000 compilations, causing significant overhead (benchmarked at ~3.4x slower).
**Action:** Hoist Regex instantiation to `companion object` constants when parsing geometry data or iterating over large datasets.
