## 2025-01-20 - [Optimize Long2ByteOpenHashMap lookups]
**Learning:** In performance-critical hot paths using FastUtil primitive maps (e.g., `Long2ByteOpenHashMap`), optimize by setting `defaultReturnValue` at map initialization. This allows replacing `getOrDefault(key, default)` with a single, faster primitive method call (e.g., `get(key)`) to bypass secondary lookups and boxing overhead.
**Action:** Use `map.defaultReturnValue(defaultValue)` and `map.get(key)` instead of `map.getOrDefault(key, defaultValue)` for FastUtil primitive maps.
