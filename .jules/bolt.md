## 2024-05-22 - Arrays.fill Bottleneck in ActiveSectionTracker
**Learning:** `Arrays.fill` on 32x32x32 `long` arrays (32KB) takes ~10-30µs, which becomes a significant bottleneck (approx 10% of execution time) in `ActiveSectionTracker` during high-throughput section streaming (e.g. flying). This is especially wasteful for empty sections which are frequent.
**Action:** Implemented a dual-cache system (`CLEAN_ARRAY_CACHE` and `DIRTY_ARRAY_CACHE`) in `WorldSection` to track and reuse already-zeroed arrays, avoiding `Arrays.fill` entirely for empty sections.

## 2024-05-22 - FabricLoader Dependency in VoxyCommon
**Learning:** `VoxyCommon` statically initializes `FabricLoader`, causing `NoClassDefFoundError` or crashes when running unit tests or benchmarks outside of a Fabric environment.
**Action:** When benchmarking or testing, modify `VoxyCommon.java` to wrap `FabricLoader` calls in a try-catch block, or run tests within a Fabric Loom environment.
