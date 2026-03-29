
## 2026-03-29 - [Optimize primitive maps with defaultReturnValue]
**Learning:** Using `getOrDefault(key, default)` on FastUtil primitive maps (like `Long2ByteOpenHashMap`) incurs significant overhead compared to `get(key)` when the default value can be set beforehand. Setting `defaultReturnValue` at map initialization eliminates the need for default-value checking and allocation overhead during hot-path lookups.
**Action:** When initializing FastUtil primitive maps where a consistent default value is acceptable (e.g., `0` or `-1`), always use `map.defaultReturnValue(val)` and replace `getOrDefault` with `get`.
