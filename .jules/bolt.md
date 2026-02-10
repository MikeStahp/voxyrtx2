## 2026-02-10 - Optimized Empty Section Loads
**Learning:** `Arrays.fill` on large arrays (32x32x32 longs = 256KB) was a significant bottleneck (~10% execution time).
**Action:** Implemented dual object pooling (clean/dirty caches) to skip re-initialization for already-zeroed arrays.
