## 2026-03-25 - Optimize Mapper.forceResaveStates()
**Learning:** In `Mapper.java`, `forceResaveStates()` iterates over thousands of values to save them. It was using `indexOf(entry)` on an `ObjectArrayList` (which is O(N)) for every entry to verify the ID, resulting in O(N^2) complexity and significant CPU time spent during world loads/saves where mappings are updated.
**Action:** Replaced `arr.indexOf(entry) != entry.id` with `arr.get(entry.id) != entry`, bringing the verification down to O(1) per entry and eliminating a performance bottleneck on mapping saves.
