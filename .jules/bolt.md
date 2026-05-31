## 2024-05-18 - FastUtil getOrDefault Boxing Overhead
**Learning:** FastUtil primitive maps (like `Long2ByteOpenHashMap`) suffer from autoboxing and potentially double map lookups when using the interface-level `getOrDefault()` method, particularly on hot paths like chunk mesh update routing.
**Action:** Always set `defaultReturnValue` during map initialization and query using the primitive-optimized `.get()` method instead to maintain high throughput and avoid redundant map checks.
