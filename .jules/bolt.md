## 2024-04-26 - FastUtil Primitive Map Lookup Optimization
**Learning:** In performance-critical hot paths using FastUtil primitive maps (like `Long2ByteOpenHashMap`), the default `getOrDefault(key, default)` implementation performs an implicit `containsKey(key)` secondary lookup resulting in double-hashing overhead and autoboxing.
**Action:** Always configure the primitive map's default return value explicitly using `.defaultReturnValue(default)` at initialization, and replace `getOrDefault` calls with the direct `get(key)` method to halve the lookup time and eliminate boxing.
