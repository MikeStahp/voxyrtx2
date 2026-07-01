## 2024-05-24 - FastUtil primitive map `getOrDefault` optimization
**Learning:** `getOrDefault` on fastutil primitive maps can sometimes fall back to the generic `Map` interface default method (depending on version and map type), resulting in a redundant `containsKey` check (2 lookups instead of 1) or object boxing overhead.
**Action:** When the default return value is known, configure it via `defaultReturnValue(value)` during map instantiation and replace `getOrDefault(key, fallback)` with the primitive `get(key)` unboxed native getter.
