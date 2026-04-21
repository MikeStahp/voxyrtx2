## 2025-02-12 - FastUtil primitive map `getOrDefault` optimization
**Learning:** FastUtil primitive maps (e.g. `Long2ByteOpenHashMap`) suffer from auto-boxing overhead and an implicit `containsKey` secondary lookup when using `getOrDefault` with a default that matches the map's configured `defaultReturnValue()`.
**Action:** In performance-critical hot paths, optimize by setting `defaultReturnValue` at map initialization and replace `getOrDefault(key, default)` with a single, faster primitive method call like `get(key)`.
