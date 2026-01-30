## 2024-05-23 - [Location Object Allocation in Loops]
**Learning:** Instantiating `android.location.Location` objects inside hot loops (e.g., filtering thousands of bus stops) is extremely expensive due to object allocation overhead.
**Action:** Use `Location.distanceBetween` static method with a reused `FloatArray` to avoid object allocation. Benchmarks showed a ~2.6x speedup in raw calculation throughput.
