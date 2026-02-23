## 2024-05-23 - Dual-cache array recycling optimization
**Learning:** Arrays.fill on large arrays (32x32x32 longs) is surprisingly costly (~14µs) when done frequently. Maintaining a separate cache for "clean" (zeroed) arrays allows skipping this initialization completely for new/empty sections, yielding a 10x-20x speedup for empty section acquisition.
**Action:** When optimizing object pooling, consider the *state* of the pooled objects. If initialization is expensive and predictable (e.g., zeroing), segregate the pool into "clean" and "dirty" states to avoid redundant work.
