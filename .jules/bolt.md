## 2024-05-15 - Fast ResourceLocation to Biome mapping
**Learning:** Calling `.toString()` on `ResourceLocation` objects in hot paths like `getIdForBiome` causes heavy memory allocations.
**Action:** Always map `ResourceLocation` directly using `ConcurrentHashMap<ResourceLocation, BiomeEntry> resourceLocation2biomeEntry` rather than relying on `.toString()`. Note that we MUST NOT map `Holder<Biome>` directly since these holders are bound to specific `World`s / `Level`s which would cause severe memory leaks and map bloating over time as worlds are created and destroyed.
