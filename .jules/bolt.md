
## 2024-05-30 - FastUtil getOrDefault allocations and overhead
**Learning:** For FastUtil maps, `getOrDefault(key, default)` might cause unnecessary autoboxing or create objects for the default if not used properly. For `Object` values, using `computeIfAbsent` avoids the allocation of the default object if the key is already present. For primitive values, `defaultReturnValue(value)` allows using standard `get` without boxing overhead, avoiding the intermediate lookup `containsKey` and autoboxing overhead of `getOrDefault(key, fallback)`.
**Action:** Replaced `getOrDefault` calls with `computeIfAbsent` or `defaultReturnValue` + `get` across the codebase (e.g. `SectionUpdateRouter`, `WorldConversionFactory`, `CpuLayout`, `MixinRenderSectionManager`).
