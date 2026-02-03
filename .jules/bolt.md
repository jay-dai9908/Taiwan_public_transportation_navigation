## 2024-05-22 - [Avoid Location Object Allocation in Loops]
**Learning:** Instantiating `android.location.Location` objects inside tight loops (like filtering thousands of bus stations) causes significant GC pressure and performance overhead. A benchmark showed a ~1.2x speedup even with lightweight mocks, and it's likely much higher on actual Android devices with full `Location` objects.
**Action:** Use `Location.distanceBetween(lat1, lon1, lat2, lon2, results)` with a reused `FloatArray` buffer to calculate distance without allocating objects.
