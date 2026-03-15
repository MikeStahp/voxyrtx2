## 2024-03-15 - Mapper ResourceLocation Serialization Overhead
**Learning:** In high-frequency hot paths like voxelization coordinate mapping (`Mapper.java`), calling `.toString()` on `ResourceLocation` objects causes severe allocation overhead.
**Action:** Bypass string serialization by caching the `ResourceLocation` object directly in a `ConcurrentHashMap`. Do NOT cache `Holder<Biome>` as they are world-bound and cause memory leaks across world reloads.
