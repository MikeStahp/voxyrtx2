
## 2026-03-09 - [Optimize getIdForBiome string allocation]
**Learning:** Calling `.toString()` on resource identifiers on hot-paths (like coordinate mapping) is extremely expensive due to constant string allocation.
**Action:** Use a fast path with a `ConcurrentHashMap` mapping the direct `Holder` object to skip unwrapping and string formatting when possible.
