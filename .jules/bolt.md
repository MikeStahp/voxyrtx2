## 2024-05-24 - Mapper.java Biome Lookups String Serialization
**Learning:** In high-frequency hot paths like voxelization coordinate mapping (`Mapper.java`), calling `.toString()` on resource identifiers (`biome.unwrapKey().get().location().toString()`) causes severe allocation overhead because it allocates a new String on every block mapping.
**Action:** Bypass string serialization by caching the `ResourceLocation` object directly in a `ConcurrentHashMap` (`resource2biomeEntry`). Do NOT cache `Holder<Biome>` as they are world-bound and cause memory leaks across world reloads.
