## 2024-03-20 - Initializing Bolt Journal
**Learning:** Journal started.
**Action:** Keep logging critical learnings.

## 2024-03-20 - Mapper.java ResourceLocation and indexOf Optimizations
**Learning:** `getIdForBiome` is frequently called and calling `.toString()` on a `ResourceLocation` object causes significant allocation overhead. Additionally, verifying array integrity using `.indexOf(entry)` on large lists causes severe O(N^2) overhead during state resaves.
**Action:** Used `ConcurrentHashMap<ResourceLocation, BiomeEntry>` to cache object lookups and bypassed string allocations in the hot path. Replaced `.indexOf(entry) != entry.id` with `get(entry.id) != entry` for O(1) performance.
