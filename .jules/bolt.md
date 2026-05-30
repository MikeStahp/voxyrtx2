## 2024-05-13 - [FastUtil Map getOrDefault performance]
**Learning:** FastUtil primitive maps (e.g. Long2ByteOpenHashMap) implicit default is 0 for primitives and can be configured with `defaultReturnValue(value)`. Calling `getOrDefault` can trigger boxed/unboxed conversion and double-lookup penalties (like `containsKey`), which is inefficient in performance critical paths.
**Action:** Configure default value when instantiating the FastUtil primitive map, then use `.get(key)` instead of `getOrDefault`. This bypasses double lookup and boxing issues.
