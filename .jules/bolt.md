## 2024-03-19 - Voxelization String Serialization Overhead
**Learning:** In high-frequency hot paths like voxelization coordinate mapping, calling `.toString()` on `ResourceLocation` objects causes severe allocation overhead and GC pressure. Caching `Holder<Biome>` directly leads to memory leaks across world reloads since they are world-bound.
**Action:** Bypass string serialization by caching the `ResourceLocation` object directly in a `ConcurrentHashMap` instead of the `Holder` itself.
