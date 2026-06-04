## 2024-06-04 - FastUtil Primitive Map Lookups
**Learning:** Using `getOrDefault(key, fallback)` on FastUtil primitive maps (`Reference2IntOpenHashMap`) causes unnecessary autoboxing or falls back to the less optimal object-based Map interface methods, introducing overhead in hot paths (like block iteration).
**Action:** Always configure the default return value during initialization (e.g., `map.defaultReturnValue(-1)`) and use the unboxed native getter (`map.getInt(key)`) to avoid autoboxing and redundant `containsKey` checks.
