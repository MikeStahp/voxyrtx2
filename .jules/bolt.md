## 2024-05-18 - FastUtil Primitive Map Optimization
**Learning:** In performance-critical hot paths (like `SectionUpdateRouter`), using `.getOrDefault()` on FastUtil primitive maps (e.g., `Long2ByteOpenHashMap`) causes auto-boxing and redundant secondary lookups when querying for the default value (e.g., `(byte) 0`).
**Action:** Always pre-configure `defaultReturnValue((byte) 0)` during map initialization and use `.get(key)` directly on the hot path to avoid the `containsKey` overhead and boxing entirely.
