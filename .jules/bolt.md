## 2024-05-23 - Lazy Allocation & Zero-Fill Optimization
**Learning:** `Arrays.fill` on large arrays (32KB longs) was identified as a 10% performance cost in world loading. Reusing arrays via a dirty cache exacerbated this as they needed clearing.
**Action:** Implemented a dual-cache system (`CLEAN_CACHE` and `DIRTY_CACHE`) and lazy allocation. Sections that are released as empty (AIR) recycle their arrays into the clean cache, allowing subsequent AIR sections to acquire pre-cleared arrays without `Arrays.fill`.
