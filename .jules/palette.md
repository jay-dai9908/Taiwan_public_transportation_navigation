## 2025-05-15 - Search Input Accessibility Pattern
**Learning:** Search inputs in the app (e.g., `BusStatusScreen`) lacked standard accessibility features like `singleLine` constraints and clear buttons, making it harder for users to manage input.
**Action:** When encountering search fields, always enforce `singleLine = true` and include a conditionally rendered trailing icon (e.g., `Icons.Filled.Clear`) to allow easy clearing of text.
