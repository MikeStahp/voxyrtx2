
## 2024-05-19 - Avoid unnecessary Arrays.fill in WorldSection loaded empty
**Learning:** In Voxy, `Arrays.fill` during empty `WorldSection` loading accounts for ~10% of execution time. This is because arrays are aggressively recycled.
**Action:** Splitting the reuse array cache into `CLEAN_ARRAY_CACHE` and `DIRTY_ARRAY_CACHE` allows us to track arrays that are functionally zeroed and skip redundant `Arrays.fill` calls when a section loads empty air.
