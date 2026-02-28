package me.cortex.voxy.common.world;

import me.cortex.voxy.common.world.other.Mapper;

public class ArrayCleanTest {
    public static void main(String[] args) throws Exception {
        System.out.println("Starting array clean test...");

        ActiveSectionTracker tracker = new ActiveSectionTracker(6, (section) -> {
            // Emulate a section that failed to load / is empty
            return 1;
        }, 1024);

        // 1. Acquire an empty section.
        // It will be zero-filled by the tracker (and marked clean).
        WorldSection section1 = tracker.acquire(0, 0, 0, 0, false);

        // Verify it was marked clean
        if (!section1.isArrayClean) {
            throw new RuntimeException("Section 1 array should be marked clean after empty load");
        }

        // Verify the array is actually zeroes
        for (long l : section1.data) {
            if (l != 0) {
                throw new RuntimeException("Section 1 array contains non-zero data");
            }
        }

        long[] originalArray = section1.data;

        // 2. Mark the section dirty by writing to it
        section1.set(0, 0, 0, 12345L);
        if (section1.isArrayClean) {
            throw new RuntimeException("Section 1 array should be dirty after writing to it");
        }

        // 3. Release the section
        // This will put it into the tracker's LRU cache.
        section1.release();

        // Flush the LRU cache by acquiring enough new sections to evict section1
        for (int i = 1; i <= 1024; i++) {
            WorldSection s = tracker.acquire(0, i, 0, 0, false);
            s.release();
        }

        // 4. Now acquire a new section. It should poll the DIRTY array cache from the object pool.
        WorldSection section2 = tracker.acquire(0, 1025, 0, 0, false);

        // Verify it was polled from the DIRTY pool and the tracker re-filled it with 0s.
        if (!section2.isArrayClean) {
             throw new RuntimeException("Section 2 array should be clean after empty load re-fill");
        }

        for (long l : section2.data) {
            if (l != 0) {
                throw new RuntimeException("Section 2 array contains non-zero data - it wasn't re-filled!");
            }
        }

        System.out.println("Array clean test passed!");
    }
}
