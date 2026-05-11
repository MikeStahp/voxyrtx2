## 2024-05-11 - FastUtil getOrDefault vs defaultReturnValue
**Learning:** In FastUtil primitive maps, `getOrDefault(key, default)` performs an implicit, redundant `containsKey(key)` secondary lookup internally when called with a default matching the map's configured `defaultReturnValue()`. This is slower than using `get(key)` which directly returns the `defaultReturnValue()` on a miss.
**Action:** When initializing FastUtil primitive maps, explicitly set `defaultReturnValue`, and replace `getOrDefault` with `get`.
