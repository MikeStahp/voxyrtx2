## 2024-06-23 - [FastUtil Map Micro-optimization]
**Learning:** In fastutil primitive maps (like `Long2ByteOpenHashMap`), the `getOrDefault` method is a default interface method. If the internal `get` method returns the `defaultReturnValue()`, it must perform a secondary `containsKey` check. This effectively doubles the lookup time for missing keys on hot paths.
**Action:** When using fastutil primitive maps, explicitly configure `defaultReturnValue(fallback)` during map instantiation and replace `getOrDefault` with the unboxed native getter (e.g., `get(key)`).
