## 2026-04-20 - FastUtil primitive map getOrDefault overhead
**Learning:** In performance-critical hot paths using FastUtil primitive maps (e.g., `Long2ByteOpenHashMap`), calling `getOrDefault(key, default)` performs an implicit, redundant `containsKey(key)` secondary lookup if the returned value matches the map's configured `defaultReturnValue()`.
**Action:** Optimize by explicitly setting `defaultReturnValue` at map initialization (e.g., `map.defaultReturnValue((byte) 0);`) and replacing `getOrDefault(key, default)` with a single, faster primitive method call (e.g., `get(key)`).
