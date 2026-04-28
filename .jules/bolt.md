## 2024-06-25 - FastUtil primitive map getOrDefault allocations
**Learning:** In fastutil, `getOrDefault` calls `containsKey` which causes a secondary lookup when returning the default value. If `defaultReturnValue` is set, calling `get()` achieves the same behavior but avoids the extra lookup and possible autoboxing.
**Action:** When using FastUtil primitive maps, prefer setting `defaultReturnValue` and calling `get` over using `getOrDefault` for better performance.
