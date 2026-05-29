## 2024-05-24 - FastUtil Primitive Map Optimizations
**Learning:** By default, using `getOrDefault` on fastutil's primitive maps (like `Long2ByteOpenHashMap` and `Reference2IntOpenHashMap`) can incur performance penalties. Depending on the version, it falls back to the Java Map interface (causing autoboxing) or performs a double-lookup using `containsKey`.
**Action:** Always explicitly configure `defaultReturnValue` at map instantiation, and use the primitive `.get()` or `.getInt()` query methods directly to bypass these overheads on hot paths.
