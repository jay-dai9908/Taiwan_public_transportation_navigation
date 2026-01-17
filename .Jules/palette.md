## 2026-01-17 - Icon Usage Consistency
**Learning:** Existing code (`NearbyStopsScreen.kt`) uses `Icons.Default.*` (which aliases to `Icons.Filled.*`), but the convention is `Icons.Filled.*`. Mixing these can be confusing.
**Action:** Stick to `Icons.Filled.*` as per explicit convention, but be aware of `Icons.Default` usage when reading existing code.
