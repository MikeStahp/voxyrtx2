## 2024-06-13 - FastUtil Map Autoboxing
**Learning:** `getOrDefault(Object key, V defaultValue)` on primitive FastUtil maps (e.g., `Long2ByteOpenHashMap`) falls back to standard Java `Map` interface implementation, causing unnecessary autoboxing (long -> Long, byte -> Byte) and potentially an extra `containsKey` check under the hood.
**Action:** Always configure primitive FastUtil maps with `defaultReturnValue(fallback)` at initialization and use the native unboxed getter (e.g., `get(long key)`) in hot paths (like `SectionUpdateRouter.java`) to maintain primitive performance guarantees.
