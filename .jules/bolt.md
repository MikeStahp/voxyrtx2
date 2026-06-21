## 2024-05-24 - Primitive Map Unboxing
**Learning:** Replaced `getOrDefault(key, fallback)` with `get(key)` on primitive fastutil maps like `Long2ByteOpenHashMap` by explicitly setting `defaultReturnValue((byte) 0)` during map initialization. This saves the cost of an extra `.containsKey` lookup and autoboxing implicit in `getOrDefault`.
**Action:** Next time when initializing primitive fastutil maps, define `defaultReturnValue` at instantiation. Then use the fast native `.get()` (or specific `.get(long)` etc) instead of `.getOrDefault()`.
