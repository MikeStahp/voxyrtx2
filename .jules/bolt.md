## 2024-05-19 - [FastUtil Primitive Map Getter Optimization]
**Learning:** Using `getOrDefault(key, fallback)` on FastUtil primitive maps (like `Long2ByteOpenHashMap`) introduces redundant `.containsKey()` checks and autoboxing overhead.
**Action:** Explicitly configure the map's default return value during initialization (e.g., `map.defaultReturnValue((byte) 0)`) and use the unboxed native getter (`get(key)`) to bypass the redundant checks.
