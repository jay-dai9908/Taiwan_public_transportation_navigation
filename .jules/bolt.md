## 2025-10-21 - [Regex Compilation in Loops]
**Learning:** Compiling `Regex` (or `Pattern`) inside a loop is significantly expensive (~2-5x slower). Hoisting it to a static constant avoids repeated compilation.
**Action:** Always hoist `Regex` instantiation to `companion object` or top-level properties when used in frequently executed paths.
