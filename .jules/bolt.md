## 2024-05-28 - Fastutil Primitive Map Boxing
**Learning:** `getOrDefault` on primitive Fastutil maps (like `Long2ByteOpenHashMap`) often lacks a primitive-optimized overload in some library versions, leading to implicit boxing/unboxing overhead.
**Action:** Always configure `defaultReturnValue` at map initialization and use the `.get()` method instead, which is strictly unboxed.
