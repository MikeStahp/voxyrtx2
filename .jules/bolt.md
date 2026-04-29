## 2024-05-24 - FastUtil Primitive map defaultReturnValue Optimization
**Learning:** In performance-critical hot paths, using FastUtil's `Long2ByteOpenHashMap.getOrDefault(key, default)` internally checks `containsKey()`. If the map is initialized with `defaultReturnValue(default)`, calling `get(key)` bypasses this implicit check and auto-boxing.
**Action:** Always set `defaultReturnValue` at initialization for FastUtil primitive maps and use `.get()` instead of `.getOrDefault()` when dealing with fallbacks that match the map's default value.
