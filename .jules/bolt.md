## 2025-06-19 - Replace Hot-Path String Conversions with ResourceLocation Objects
**Learning:** Calling `.toString()` on `ResourceLocation` inside hot paths (e.g., retrieving mapping IDs during biome processing) causes severe and unnecessary string allocation overhead.
**Action:** Always prefer using `ResourceLocation` objects directly as map keys (e.g., `ConcurrentHashMap<ResourceLocation, BiomeEntry>`) to avoid String allocations in hot loops.
