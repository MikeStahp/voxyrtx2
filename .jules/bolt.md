## 2024-05-24 - [Avoid String serialization in hot paths]
**Learning:** In high-frequency hot paths like voxelization coordinate mapping (`Mapper.java`), calling `.toString()` on resource identifiers causes severe allocation overhead.
**Action:** Bypass string serialization by caching the `ResourceLocation` object directly in a `ConcurrentHashMap`. Do NOT cache `Holder<Biome>` as they are world-bound and cause memory leaks across world reloads.
