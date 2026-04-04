import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import java.util.Random;

public class test_perf3 {
    public static void main(String[] args) {
        Long2ByteOpenHashMap map = new Long2ByteOpenHashMap();
        map.defaultReturnValue((byte)0);
        Random r = new Random(0);
        for (int i = 0; i < 10000; i++) {
            map.put((long)i*2, (byte)r.nextInt());
        }

        long[] lookups = new long[100000];
        for (int i = 0; i < lookups.length; i++) {
            lookups[i] = (long)i;
        }

        long start = System.nanoTime();
        long sum = 0;
        for (int j = 0; j < 1000; j++) {
            for (int i = 0; i < lookups.length; i++) {
                sum += map.get(lookups[i]);
            }
        }
        System.out.println("get Time: " + (System.nanoTime() - start) / 1000000.0 + "ms " + sum);

        start = System.nanoTime();
        sum = 0;
        for (int j = 0; j < 1000; j++) {
            for (int i = 0; i < lookups.length; i++) {
                if (map.containsKey(lookups[i])) {
                    sum += map.get(lookups[i]);
                }
            }
        }
        System.out.println("containsKey+get Time: " + (System.nanoTime() - start) / 1000000.0 + "ms " + sum);

        start = System.nanoTime();
        sum = 0;
        for (int j = 0; j < 1000; j++) {
            for (int i = 0; i < lookups.length; i++) {
                sum += map.get(lookups[i]);
            }
        }
        System.out.println("get Time: " + (System.nanoTime() - start) / 1000000.0 + "ms " + sum);

        start = System.nanoTime();
        sum = 0;
        for (int j = 0; j < 1000; j++) {
            for (int i = 0; i < lookups.length; i++) {
                if (map.containsKey(lookups[i])) {
                    sum += map.get(lookups[i]);
                }
            }
        }
        System.out.println("containsKey+get Time: " + (System.nanoTime() - start) / 1000000.0 + "ms " + sum);
    }
}
