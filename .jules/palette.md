## 2024-05-23 - Search UX Patterns
**Learning:** Compose TextFields for search require manual implementation of "Clear" button and IME actions (Search/Done) to feel native. Empty states for filtered lists are critical for user confidence.
**Action:** Always wrap Search TextFields in a reusable component or pattern that includes clear actions and keyboard handling. Ensure every list has a `filteredList.isEmpty()` check.
