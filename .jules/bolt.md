
## 2024-05-18 - [FastUtil Map Unboxed Access]
**Learning:** In performance-critical hot paths (like `SectionUpdateRouter`), using FastUtil primitive maps (e.g., `Long2ByteOpenHashMap`) with `getOrDefault(key, default)` causes unnecessary overhead due to auto-boxing and an internal redundant `containsKey` check if the map has to fallback.
**Action:** Always call `defaultReturnValue(default)` during map initialization to correctly configure the fallback value. This enables replacing `getOrDefault` with the much faster `get(key)` method, ensuring purely unboxed primitive operations in hot loops.
