## 2024-05-22 - [Empty States in Compose Lists]
**Learning:** Search results in Compose often result in blank screens when no matches are found, which users may mistake for a broken app or loading state.
**Action:** Always wrap `LazyColumn` with an explicit check for empty data (when not loading) and provide a centered "No results" state with an icon and text.
