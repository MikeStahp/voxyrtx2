## 2024-05-18 - Replace O(N) indexOf with O(1) index-based lookups
**Learning:** In `Mapper.java`'s `forceResaveStates()`, calling `indexOf` on `ObjectArrayList` for entries that are placed exactly at their ID causes an O(N^2) bottleneck during world loads/saves.
**Action:** Use O(1) index-based lookups (e.g., `arr.get(entry.id) != entry`) instead of O(N) `indexOf` calls to prevent severe performance degradation when dealing with a large number of block states or biomes.
