## 2024-05-17 - FastUtil primitive lookup optimization in SectionUpdateRouter
**Learning:** `Long2ByteOpenHashMap.getOrDefault(key, default)` in FastUtil causes redundant `containsKey()` checks internally if the retrieved value matches the default map value, slowing down performance-critical hot paths.
**Action:** Always configure `map.defaultReturnValue(default)` during initialization of primitive FastUtil maps, and replace `getOrDefault(key, default)` with the single-method `get(key)` to bypass autoboxing and redundant lookups.
