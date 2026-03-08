## 2024-05-15 - [WorldSection Arrays.fill micro-optimization]
**Learning:** In `ActiveSectionTracker.java`, when a new section load returns status 1 (meaning it was not loaded/empty/air), `Arrays.fill(section.data, 0)` is used to initialize the array with air.
**Action:** The memory hints that this takes ~10% of execution time. I can use two separate caches for clean and dirty arrays in `WorldSection` to skip the `Arrays.fill(section.data, 0)` call entirely when taking arrays from the clean cache.
