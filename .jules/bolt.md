## 2024-05-15 - [Bypass String Allocation in Hot Paths]
**Learning:** In high-frequency hot paths like voxelization coordinate mapping (`Mapper.java`), calling `.toString()` on resource identifiers causes severe allocation overhead.
**Action:** Bypass string serialization by caching the `ResourceLocation` object directly in a `ConcurrentHashMap`. Do NOT cache `Holder<Biome>` as they are world-bound and cause memory leaks across world reloads.
