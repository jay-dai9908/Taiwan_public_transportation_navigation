## 2024-05-21 - [Search Input Pattern]
**Learning:** Search fields in this app require a trailing 'Clear' icon button (conditionally shown) to allow users to quickly reset the search.
**Action:** Always add `trailingIcon` with `Icons.Filled.Clear` to search `TextField`s, ensuring it's only visible when text is present.
