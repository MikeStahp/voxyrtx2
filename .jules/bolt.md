## 2025-02-12 - [SectionUpdateRouter FastUtil defaultReturnValue Micro-Optimization]
**Learning:** FastUtil maps like `Long2ByteOpenHashMap` have an internal `.containsKey` check when `getOrDefault` is called, which can add overhead on extremely hot paths like `SectionUpdateRouter`. Setting `defaultReturnValue` allows using `get()` instead, skipping the extra check and potential autoboxing in some versions.
**Action:** Always configure `defaultReturnValue` for primitive FastUtil maps in hot paths (like tracking/routing maps) to utilize the faster `get()` over `getOrDefault()`.
