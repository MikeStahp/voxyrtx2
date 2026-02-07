## 2025-02-18 - WorldSection Array Reuse Optimization
**Learning:** Voxel chunk management incurs high cost from `Arrays.fill` during reuse. A Dual Cache system (Clean/Dirty) effectively mitigates this by tracking array state across lifecycles.
**Action:** When implementing object pooling for large data structures (like 32^3 long arrays), always track the "clean" state to avoid redundant zeroing.
