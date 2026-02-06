## 2024-05-22 - Empty States in Filtered Lists
**Learning:** Users often assume an app is broken or "stuck" when a search yields no results and the screen remains blank. Explicit empty states with iconography (like `Icons.Filled.Info`) provide necessary feedback and confirmation that the system is working but simply found no matches.
**Action:** Always implement an `else if (list.isEmpty())` branch when displaying filtered collections, providing a helpful message and icon.
