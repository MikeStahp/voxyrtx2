## 2024-05-14 - [Default Return Values in FastUtil Maps]
**Learning:** FastUtil's `getOrDefault(key, default)` method checks `containsKey` internally. When the provided `default` is the same as the map's configured default return value, this causes a redundant boxing and lookup. Setting `defaultReturnValue` at map initialization and using `.get(key)` instead enables fast, unboxed lookups.
**Action:** When using FastUtil primitive maps in performance-critical hot paths, initialize them with `defaultReturnValue` and use the primitive `.get(key)` method instead of `.getOrDefault(key, default)`.
