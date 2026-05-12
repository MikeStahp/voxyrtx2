## 2025-05-12 - FastUtil primitive map lookup optimization
**Learning:** For FastUtil primitive maps, setting `.defaultReturnValue(defaultValue)` and calling `.get(key)` is faster than using `.getOrDefault(key, defaultValue)` because it bypasses the redundant implicit `.containsKey(key)` secondary lookup.
**Action:** When creating new primitive maps, explicitly configure `defaultReturnValue` at instantiation. For existing lookups in hot paths, verify the map's default return value is set and switch `getOrDefault` to `get`.
