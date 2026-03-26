## 2024-05-20 - [O(N^2) Bottleneck in forceResaveStates]
**Learning:** Checking registry integrity via `indexOf` on `ObjectArrayList` for validation purposes scales as O(N^2) in `Mapper.forceResaveStates()`. Mod registries can grow to thousands of elements, causing significant CPU time blocks.
**Action:** Use O(1) direct index lookups (`arr.get(entry.id) != entry`) since `entry.id` enforces the 1:1 index-id mapping. This transforms validation to O(N).
