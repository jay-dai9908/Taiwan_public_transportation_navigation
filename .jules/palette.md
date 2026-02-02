## 2024-05-22 - Empty States in Compose Lists
**Learning:** Jetpack Compose `LazyColumn` has no built-in "empty view" support, leaving screens blank when filters exclude all results. This confuses users who might think the app is broken or loading indefinitely.
**Action:** Always implement an explicit `if (list.isEmpty())` check surrounding the `LazyColumn` to render a helpful empty state composable with an icon and guidance.
