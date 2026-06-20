## 2024-06-25 - [FastUtil getOrDefault Boxing Overhead]
**Learning:** In fastutil primitive maps, `getOrDefault` may invoke `containsKey` internally, causing two map lookups and sometimes auto-boxing when keys are missing.
**Action:** Configure the primitive map's `defaultReturnValue` at instantiation, and use the unboxed `get()` or `getInt()` native method instead to maximize performance in hot paths.
