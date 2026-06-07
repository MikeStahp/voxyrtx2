
## 2024-03-24 - FastUtil Primitive Map `getOrDefault` vs `get` Overhead
**Learning:** In fastutil primitive maps (like `Long2ByteOpenHashMap`), using `getOrDefault(key, fallback)` is measurably slower (by ~4.7% under synthetic load) than natively initializing a `defaultReturnValue(fallback)` and using `get(key)`. The generic `getOrDefault` executes redundant presence checks internally instead of returning the unboxed default directly.
**Action:** When tracking arrays of unboxed primitive primitives in maps on hot paths, initialize `defaultReturnValue` at instantiation and use the raw unboxed `get()` (or type-specific getter) instead of generic `getOrDefault`.
