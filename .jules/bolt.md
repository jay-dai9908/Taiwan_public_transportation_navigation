# Bolt's Journal

## 2024-05-23 - [Regex Instantiation in Loops]
**Learning:** parsing `LINESTRING` geometry in `RouteStopsViewModel` involved creating a new `Regex("\\s+")` for every coordinate pair. For long routes (1000+ points), this causes significant overhead. Hoisting to a static constant is essential.
**Action:** Review all loops for `Regex` instantiations and hoist them to companion objects.
