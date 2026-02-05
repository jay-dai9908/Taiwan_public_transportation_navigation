## 2026-02-05 - Search Input Patterns in Compose
**Learning:** Users expect 'Clear' buttons in search fields, but standard `TextField` doesn't provide them automatically. Implementing this requires explicit `trailingIcon` logic and `singleLine` configuration to match platform expectations.
**Action:** Always wrap search `TextField` implementations with standard accessibility features: leading search icon, conditional trailing clear icon, `singleLine=true`, and `ImeAction.Search` handling.
