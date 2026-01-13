## 2026-01-13 - [Hoisted Regex Instantiation]
**Learning:** Instantiating `Regex` inside a loop (especially for parsing coordinates) is a significant bottleneck (~4x slower). Hoisting it to a `companion object` constant is a simple, high-impact fix.
**Action:** Always check loop bodies for object allocations like `Regex`, `SimpleDateFormat`, or `Gson` and hoist them.
