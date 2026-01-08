# Palette's Journal

## 2024-05-22 - Accessibility in Icon Buttons
**Learning:** Icon-only buttons (like search clear, back navigation) are frequently missed in accessibility reviews.
**Action:** Always verify icon-only buttons have `contentDescription` or specific ARIA labels.

## 2024-05-22 - Empty States
**Learning:** Filtered lists (like search results) often lack empty states, leaving users confused if the app is broken or just has no results.
**Action:** Always implement an explicit empty state with an icon and helpful text when a list is empty after filtering.
