## 2024-05-24 - Optimizing primitive FastUtil maps
**Learning:** FastUtil primitive maps (like `Long2ByteOpenHashMap`) inherently default to `0` when `getOrDefault` is called, but explicitly setting `defaultReturnValue` and using `get` avoids auto-boxing and an implicit `containsKey` lookup. This is particularly critical in hot paths like chunk mesh routing (`SectionUpdateRouter`).
**Action:** Always configure `defaultReturnValue` during initialization and use direct `get()` calls for primitive maps in performance-sensitive sections to eliminate boxing overhead.
