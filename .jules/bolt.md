
## 2024-06-25 - FastUtil Primitive map defaultReturnValue placebo
**Learning:** Replacing `getOrDefault(key, defaultValue)` on FastUtil primitive maps with a pre-configured `defaultReturnValue(defaultValue)` and calls to the unboxed native getter (e.g., `getInt(key)`) is a meaningless placebo micro-optimization. FastUtil provides primitive-specialized overrides for `getOrDefault` (e.g., `int getOrDefault(Object key, int defaultValue)` or `byte getOrDefault(long key, byte defaultValue)`) which resolve directly via the Java compiler, do not autobox, and do not perform redundant internal `containsKey` checks.
**Action:** Do not blindly replace `getOrDefault` with `defaultReturnValue` and `get` on FastUtil primitive maps. Only use it when it logically simplifies code or if you are specifically working around maps lacking specialized `getOrDefault` (which FastUtil primitive maps do have).

## 2024-06-25 - UnifiedServiceThreadPool Polling Wait
**Learning:** `UnifiedServiceThreadPool` was managing thread resizing and shutdown by using busy-wait loops with `Thread.sleep(50)` and `Thread.sleep(100)`. This causes thread scheduling overhead and increases latency in thread pool lifecycle management.
**Action:** Replace `Thread.sleep` loops waiting for condition changes with standard Java `wait()` and `notifyAll()` synchronization on the shared monitor object (`this.threads` in this case). Always remember to call `notifyAll()` when the condition changes (e.g., when adding a thread, or when a thread exits).
