## 2025-02-12 - FastUtil Object Maps vs Primitive Maps
**Learning:** `Long2ByteOpenHashMap.get(long)` is a primitive getter which bypasses auto-boxing and returns the default value (0) instead of throwing NPE. Using `.defaultReturnValue((byte)0)` ensures the fallback logic of `.getOrDefault(..., (byte)0)` remains intact while improving performance by avoiding autoboxing overhead.
**Action:** Replace `getOrDefault` with primitive getter `.get(long)` for FastUtil primitive maps, and explicitly set `.defaultReturnValue(fallback)` during map instantiation.
