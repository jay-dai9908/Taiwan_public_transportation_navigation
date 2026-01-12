## 2024-05-23 - Regex Performance in Android/Kotlin
**Learning:** Instantiating `Regex` inside loops or frequent function calls (like sorting comparators) in Kotlin causes significant performance overhead because it compiles `java.util.regex.Pattern` every time.
**Action:** Always hoist `Regex` instantiation to a `companion object` constant or a top-level private property.

## 2024-05-23 - Benchmarking in Restricted Environments
**Learning:** When `kotlinc` or `gradle` is unavailable, standalone Java scripts (`javac`) are an effective way to verify logic and benchmark core algorithms (like string processing) that behave similarly across JVM languages.
**Action:** Use `Benchmark.java` patterns to prove optimization value when full Android profiling isn't possible.
