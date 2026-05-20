
## 2024-05-30 - [FastUtil Map Optimization]
**Learning:** In FastUtil object maps, configuring `defaultReturnValue(-1)` and using primitive lookup methods like `getInt(key)` bypasses autoboxing and a redundant `.containsKey()` check performed by `getOrDefault`.
**Action:** When dynamically instantiating FastUtil maps via `computeIfAbsent`, configure the `defaultReturnValue` inside the lambda block before returning it to avoid anonymous inner classes.
