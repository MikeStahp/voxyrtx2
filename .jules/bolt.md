## 2025-01-20 - FastUtil primitive maps defaultReturnValue optimization
**Learning:** In performance-critical hot paths using FastUtil primitive maps (e.g., `Long2ByteOpenHashMap`), optimizing by setting `defaultReturnValue` at map initialization and using `.get(key)` is faster than `.getOrDefault(key, default)` due to reduced branch and default value parsing overhead.
**Action:** When initializing FastUtil primitive maps, always set `defaultReturnValue` and replace `.getOrDefault()` and `.containsKey()` with `.get()`.
