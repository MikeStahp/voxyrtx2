## 2024-05-19 - Fastutil maps
**Learning:** Fastutil map methods like `getOrDefault(key, default)` or `containsKey(key)` + `get(key)` can be optimized by setting `defaultReturnValue` on the map at initialization and simply using `get(key)`.
**Action:** Optimize fastutil usage on hot paths by setting `defaultReturnValue` and using just `get`.
