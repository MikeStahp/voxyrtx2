package me.cortex.voxy.common.world;

import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentLinkedDeque;

public class WorldSectionTest {
    public static void main(String[] args) throws Exception {
        System.out.println("Running WorldSectionTest...");
        testPoolBehavior();
        System.out.println("WorldSectionTest Passed!");
    }

    public static void testPoolBehavior() throws Exception {
        // Access the private static cache
        Field cacheField = WorldSection.class.getDeclaredField("ARRAY_REUSE_CACHE");
        cacheField.setAccessible(true);
        @SuppressWarnings("unchecked")
        ConcurrentLinkedDeque<long[]> cache = (ConcurrentLinkedDeque<long[]>) cacheField.get(null);

        // Clear the cache
        cache.clear();

        long[] array1 = new long[1]; // length 1
        long[] array2 = new long[2]; // length 2

        // Create dummy sections to release
        WorldSection section1 = WorldSection._createRawUntrackedUnsafeSection(0, 0, 0, 0);
        Field dataField = WorldSection.class.getDeclaredField("data");
        dataField.setAccessible(true);
        dataField.set(section1, array1);

        WorldSection section2 = WorldSection._createRawUntrackedUnsafeSection(0, 0, 0, 1);
        dataField.set(section2, array2);

        // Release them
        // This will add them to the pool.
        section1._releaseArray();
        section2._releaseArray();

        // Check order
        long[] firstPolled = cache.poll();
        long[] secondPolled = cache.poll();

        // Check what we got
        boolean isFifo = (firstPolled == array1 && secondPolled == array2);
        boolean isLifo = (firstPolled == array2 && secondPolled == array1);

        System.out.println("Polled 1 length: " + (firstPolled != null ? firstPolled.length : "null"));
        System.out.println("Polled 2 length: " + (secondPolled != null ? secondPolled.length : "null"));

        // After Bolt's optimization, we expect LIFO behavior
        if (!isLifo) {
             throw new RuntimeException("Expected LIFO behavior (array2 then array1), but got: " +
                 (isFifo ? "FIFO" : "Unknown"));
        }
        System.out.println("Verified LIFO behavior.");
    }
}
