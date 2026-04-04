import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;

public class test_perf {
    public static void main(String[] args) {
        Long2ByteOpenHashMap map = new Long2ByteOpenHashMap();
        map.defaultReturnValue((byte)0);
        long start = System.nanoTime();
        long sum = 0;
        for (int i = 0; i < 100000000; i++) {
            sum += map.get((long)i);
        }
        System.out.println("Time: " + (System.nanoTime() - start) / 1000000.0 + "ms " + sum);

        Long2ByteOpenHashMap map2 = new Long2ByteOpenHashMap();
        start = System.nanoTime();
        sum = 0;
        for (int i = 0; i < 100000000; i++) {
            sum += map2.getOrDefault((long)i, (byte)0);
        }
        System.out.println("Time2: " + (System.nanoTime() - start) / 1000000.0 + "ms " + sum);

        start = System.nanoTime();
        sum = 0;
        for (int i = 0; i < 100000000; i++) {
            sum += map.get((long)i);
        }
        System.out.println("Time3: " + (System.nanoTime() - start) / 1000000.0 + "ms " + sum);

        start = System.nanoTime();
        sum = 0;
        for (int i = 0; i < 100000000; i++) {
            sum += map2.getOrDefault((long)i, (byte)0);
        }
        System.out.println("Time4: " + (System.nanoTime() - start) / 1000000.0 + "ms " + sum);
    }
}
