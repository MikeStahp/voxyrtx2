## 2024-05-14 - Optimize FastUtil Map Lookups
**Learning:** In performance-critical hot paths using FastUtil primitive or reference-to-primitive maps (e.g., `Long2ByteOpenHashMap`, `Reference2IntOpenHashMap`), `getOrDefault(key, default)` incurs an implicit, redundant `containsKey(key)` secondary lookup.
**Action:** Optimize by setting `defaultReturnValue` at map initialization (inside a block lambda for dynamic maps). This allows replacing `getOrDefault(key, default)` with a single, faster primitive method call (e.g., `.get(key)` or `.getInt(key)`).
