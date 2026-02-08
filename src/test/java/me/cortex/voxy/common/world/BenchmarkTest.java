package me.cortex.voxy.common.world;

import me.cortex.voxy.commonImpl.VoxyCommon;

public class BenchmarkTest {
    public static void main(String[] args) {
        // Force VoxyCommon init to ensure it doesn't crash later
        try {
            boolean b = VoxyCommon.isVerificationFlagOn("test");
        } catch (Throwable t) {
            System.err.println("VoxyCommon init failed (expected in test env): " + t);
        }

        System.out.println("Starting benchmark...");

        // 1 = status Air (from WorldEngine/ActiveSectionTracker logic in acquire)
        // Note: ActiveSectionTracker constructor argument 'loader' returns int status.
        // Status 1 means "Load failed/Air", which triggers Arrays.fill(0) currently.
        ActiveSectionTracker tracker = new ActiveSectionTracker(6, section -> 1, 2<<10);

        // Warmup
        System.out.println("Warmup...");
        runLoop(tracker, 50000);

        // Bench
        System.out.println("Running benchmark...");
        long start = System.nanoTime();
        int iterations = 2000000;
        runLoop(tracker, iterations);
        long end = System.nanoTime();

        double timePerOp = (end - start) / (double)iterations;
        double totalMs = (end - start) / 1_000_000.0;

        System.out.println("Time per iteration: " + String.format("%.2f", timePerOp) + " ns");
        System.out.println("Total time: " + String.format("%.2f", totalMs) + " ms");
    }

    private static void runLoop(ActiveSectionTracker tracker, int iterations) {
        for (int i = 0; i < iterations; i++) {
             // We want cache misses to force allocation and release.
             // Cache size is 2<<10 = 2048.
             // We cycle through enough coords to overflow cache.

             int x = i % 4000;
             int y = (i / 4000) % 100;
             int z = 0;

             // nullOnEmpty=false so we get the section object
             WorldSection section = tracker.acquire(0, x, y, z, false);
             if (section != null) {
                 section.release();
             }
        }
    }
}
