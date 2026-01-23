## 2024-05-23 - [Missing Empty States in Lists]
**Learning:** Several screens (`BusStatusScreen`, `NearbyStopsScreen`) implement list filtering but lack explicit empty states, leading to user confusion when no results are found.
**Action:** When implementing filtered lists, always add an explicit `if (list.isEmpty())` block with an icon and text explanation.
