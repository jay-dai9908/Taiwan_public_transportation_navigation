## 2024-05-22 - Regex Compilation in Loops
**Learning:** Instantiating `Regex` inside a tight loop (like parsing geometry points) is extremely expensive. `String.split(Regex)` recompiles the pattern every time. Hoisting it to a static constant resulted in an 8x speedup (vs 2x expected) for coordinate parsing.
**Action:** Always hoist `Regex` to `companion object` or top-level constants when used in parsing loops or frequently called utility functions.
