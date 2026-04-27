## 2024-05-24 - [FastUtil primitive map getOrDefault overhead]
**Learning:** In fastutil primitive maps (like `Long2ByteOpenHashMap`), `getOrDefault` performs an implicit `containsKey` check and boxing, making it significantly slower than `get()`. Setting `defaultReturnValue` at initialization allows replacing `getOrDefault` with `get()` for a free performance boost.
**Action:** When working with fastutil primitive maps on hot paths, always initialize with `defaultReturnValue` and use `get()` instead of `getOrDefault()`.
