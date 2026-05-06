## 2024-05-18 - FastUtil defaultReturnValue optimization

**Learning:** When using FastUtil maps for primitive types, configuring `defaultReturnValue` allows using `.get()` directly instead of `.getOrDefault()`. This bypasses a redundant `.containsKey()` check performed internally by `getOrDefault()` when the default matches the map's default return value, improving performance in hot paths.

**Action:** Whenever using FastUtil maps (e.g. `Long2ByteOpenHashMap`, `Reference2IntOpenHashMap`), set `defaultReturnValue` during map initialization and prefer `.get()` over `.getOrDefault()`.
