
## 2024-05-24 - [Replace getOrDefault with primitive get in SectionUpdateRouter]
**Learning:** FastUtil `Long2ByteOpenHashMap` supports setting a default return value (`defaultReturnValue`), which removes the need for `getOrDefault()` lookups where the default matches the invalid/not-found state.
**Action:** Always check FastUtil collections for `defaultReturnValue` configuration to use primitive accessors instead of boxed defaults, especially in hot paths like mesh update routing.
