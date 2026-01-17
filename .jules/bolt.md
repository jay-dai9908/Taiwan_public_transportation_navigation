## 2024-05-22 - Regex Instantiation Cost
**Learning:** Instantiating `Regex` inside a loop (e.g., `str.split(Regex("\\s+"))`) is approximately 5x slower than reusing a pre-compiled `Regex` constant, even for simple patterns. This was verified with a Java benchmark on parsing coordinate strings.
**Action:** Always hoist `Regex` usage to `companion object` or top-level constants in performance-critical loops.
