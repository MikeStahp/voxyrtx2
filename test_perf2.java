import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import java.util.Random;

public class test_perf2 {
    public static void main(String[] args) {
        Long2ByteOpenHashMap map = new Long2ByteOpenHashMap();
        map.defaultReturnValue((byte)0);
        Random r = new Random(0);
        for (int i = 0; i < 100000; i++) {
            map.put(r.nextLong(), (byte)r.nextInt());
        }

        long[] lookups = new long[1000000];
        for (int i = 0; i < lookups.length; i++) {
            lookups[i] = r.nextLong();
        }

        long start = System.nanoTime();
        long sum = 0;
        for (int j = 0; j < 100; j++) {
            for (int i = 0; i < lookups.length; i++) {
                sum += map.get(lookups[i]);
            }
        }
        System.out.println("get Time: " + (System.nanoTime() - start) / 1000000.0 + "ms " + sum);

        start = System.nanoTime();
        sum = 0;
        for (int j = 0; j < 100; j++) {
            for (int i = 0; i < lookups.length; i++) {
                sum += map.getOrDefault(lookups[i], (byte)0);
            }
        }
        System.out.println("getOrDefault Time: " + (System.nanoTime() - start) / 1000000.0 + "ms " + sum);

        start = System.nanoTime();
        sum = 0;
        for (int j = 0; j < 100; j++) {
            for (int i = 0; i < lookups.length; i++) {
                sum += map.get(lookups[i]);
            }
        }
        System.out.println("get Time: " + (System.nanoTime() - start) / 1000000.0 + "ms " + sum);

        start = System.nanoTime();
        sum = 0;
        for (int j = 0; j < 100; j++) {
            for (int i = 0; i < lookups.length; i++) {
                sum += map.getOrDefault(lookups[i], (byte)0);
            }
        }
        System.out.println("getOrDefault Time: " + (System.nanoTime() - start) / 1000000.0 + "ms " + sum);
    }
}
