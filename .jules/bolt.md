## 2024-05-24 - [FastUtil Map getOrDefault vs get]
**Learning:** In fastutil, primitive map `getOrDefault` implementations perform a secondary `containsKey` check when the value matches the default return value. This adds unnecessary overhead in hot paths compared to setting `defaultReturnValue` at map creation and using `get()`.
**Action:** When working with fastutil primitive or reference-to-primitive maps (e.g., `Long2ByteOpenHashMap`), configure `defaultReturnValue` during initialization and use `.get(key)` instead of `.getOrDefault(key, default)`.
