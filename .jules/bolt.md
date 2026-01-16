## 2024-05-22 - [Pattern Compilation Overhead in Loops]
**Learning:** Instantiating `Regex` (or `Pattern`) inside a tight loop is extremely expensive (approx 3x slower) compared to using a pre-compiled constant. In Kotlin, `Regex` creates a `java.util.regex.Pattern` instance, which involves parsing the regex string.
**Action:** Always hoist `Regex` definitions to `companion object` or top-level properties when they are used inside loops or frequently called methods.
