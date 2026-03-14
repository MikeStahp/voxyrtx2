import me.cortex.voxy.common.world.other.Mapper;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;

public class MapperBenchmark {
    public static void main(String[] args) {
        System.out.println("Starting MapperBenchmark...");
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
        System.out.println("Bootstrap complete.");
    }
}
