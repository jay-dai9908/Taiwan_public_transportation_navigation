## 2025-05-15 - Search UX Improvements
**Learning:** Users searching for specific bus routes need immediate feedback when no results are found, and an easy way to clear the search query to start over. An explicit empty state prevents confusion about whether data is loading or simply non-existent.
**Action:** Implemented a standard search pattern with a conditional "Clear" button (conditionally shown when text is present) and a visual "Empty State" with icon and text when `filteredRoutes` is empty. This pattern should be reused for all search interfaces in the app.
