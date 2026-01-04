## 2025-02-25 - [Regex Sorting Optimization]
**Learning:** Sorting with complex comparators (like Regex matches) inside `sortedWith` runs the expensive operation O(N log N) times.
**Action:** Always pre-calculate expensive sort keys using a map-sort-map approach (Schwartzian transform) to reduce complexity to O(N).
