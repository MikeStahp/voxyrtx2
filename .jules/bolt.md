## 2024-05-09 - [FastUtil defaultReturnValue map optimization]
**Learning:** `Long2ByteOpenHashMap.getOrDefault(key, default)` auto-boxes return value and executes a redundant `.containsKey(key)` lookup if the supplied default matches the internal default. `Long2ByteOpenHashMap.get(key)` performs a single primitive lookup without autoboxing.
**Action:** When a primitive FastUtil map is created, set its `.defaultReturnValue(default)` once at initialization time, and then replace all `.getOrDefault(key, default)` with `.get(key)`.
