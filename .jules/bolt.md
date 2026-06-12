## 2026-06-12 - [Primitive FastUtil Maps  vs ]
**Learning:** FastUtil's primitive maps return 0 by default. Explicitly setting `.defaultReturnValue(0)` and replacing `.getOrDefault(key, 0)` with the native `.get(key)` avoids `containsKey` and autoboxing overheads in hot paths.
**Action:** When seeing `.getOrDefault` on primitive maps, check if the default value matches the implicit 0. If so, configure the default return value and use `.get(key)`.
## 2023-10-27 - [Primitive FastUtil Maps getOrDefault vs get]
**Learning:** FastUtil's primitive maps return 0 by default. Explicitly setting `.defaultReturnValue(0)` and replacing `.getOrDefault(key, 0)` with the native `.get(key)` avoids `containsKey` and autoboxing overheads in hot paths.
**Action:** When seeing `.getOrDefault` on primitive maps, check if the default value matches the implicit 0. If so, configure the default return value and use `.get(key)`.
