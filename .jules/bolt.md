## 2024-04-09 - [Optimize O(N^2) state saving in Mapper.java]
**Learning:** In `Mapper.java` `forceResaveStates()`, checking `this.blockId2stateEntry.indexOf(entry) != entry.id` caused an O(N^2) bottleneck during world loads/saves because `indexOf` is an O(N) operation inside an O(N) loop.
**Action:** Always prefer O(1) index-based lookups (e.g., `arr.get(entry.id) != entry`) over O(N) search operations when iterating through collections.
