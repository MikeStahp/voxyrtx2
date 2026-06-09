## 2024-05-19 - [Long2ByteOpenHashMap getOrDefault]
**Learning:** For FastUtil primitive maps, explicit initialization of `defaultReturnValue` and replacing `getOrDefault` with `get(key)` avoids redundant `.containsKey()` checks and autoboxing.
**Action:** Use `map.defaultReturnValue(fallback)` during map instantiation and replace `getOrDefault(key, fallback)` with `get(key)` on performance critical paths like SectionUpdateRouter.
