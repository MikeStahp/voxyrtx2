import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
public class TestFastUtil {
    public static void main(String[] args) {
        Long2ByteOpenHashMap map = new Long2ByteOpenHashMap();
        map.defaultReturnValue((byte)0);
        byte val = map.get(5L);
        System.out.println("Val: " + val);
    }
}
