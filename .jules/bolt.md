
## 2025-03-01 - Redundant Arrays.fill in empty chunk loading
**Learning:** `ActiveSectionTracker` spent up to 10% of execution time running `Arrays.fill(section.data, 0)` when loading empty sections. This can be completely avoided if the arrays are allocated from a clean cache or newly instantiated (where they are naturally zero-filled).
**Action:** Implemented a dual `CLEAN_ARRAY_CACHE` / `DIRTY_ARRAY_CACHE` in `WorldSection` to track clean vs. dirty recycled arrays. Before any expensive `Arrays.fill` operation, check `isArrayClean` first, falling back to filling and then marking clean only if necessary.
