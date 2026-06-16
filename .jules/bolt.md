
## 2024-05-24 - FastUtil Primitive Map Lookups
**Learning:** In fast paths like `SectionUpdateRouter.java` and `WorldConversionFactory.java`, calling `getOrDefault(key, default)` on FastUtil primitive maps (like `Long2ByteOpenHashMap` or `Reference2IntOpenHashMap`) causes autoboxing and unnecessary `containsKey` checks. FastUtil numeric maps return `0` (or `null` for object values) by default, and this can be overridden using `.defaultReturnValue(val)`.
**Action:** Always configure `.defaultReturnValue(val)` when initializing FastUtil primitive maps, and replace `.getOrDefault(key, val)` with `.get(key)` (or `.getInt(key)`, `.getByte(key)`, etc.) to improve throughput in hot paths.
