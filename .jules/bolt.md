## 2024-05-22 - [Regex Compilations in Route Parsing]
**Learning:** `RouteStopsViewModel` parses geometry strings (LINESTRING) from TDX API which can contain thousands of points. Re-compiling `Regex("\\s+")` inside the parsing loop caused significant overhead (~1.7x slower).
**Action:** Always check `RouteStopsViewModel` and geometry parsers for `Regex` instantiations inside loops. Hoist them to `companion object`.
