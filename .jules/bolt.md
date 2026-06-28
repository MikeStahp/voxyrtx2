## 2024-06-28 - FastUtil Primitive Map `getOrDefault` Overhead
**Learning:** `getOrDefault(key, default)` on fastutil primitive maps performs two hash table lookups (one for `get()`, and one for `containsKey()` to disambiguate the default value) if the key is missing or maps to the default value. This is significantly slower than configuring `defaultReturnValue()` and just using `get(key)`.
**Action:** Always configure `defaultReturnValue()` on fastutil primitive maps and use `.get(key)` in performance-critical paths instead of `getOrDefault`.
