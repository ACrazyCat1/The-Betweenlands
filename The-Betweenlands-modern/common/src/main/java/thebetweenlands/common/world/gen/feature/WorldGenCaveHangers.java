package thebetweenlands.common.world.gen.feature;
import java.util.function.Supplier;
import thebetweenlands.common.block.terrain.BlockHanger;
import thebetweenlands.util.CubicBezier;

public final class WorldGenCaveHangers extends WorldGenCaveMoss {
    public WorldGenCaveHangers(Supplier<BlockHanger> hanger) {
        super(hanger, new CubicBezier(0.8F, 1, 0.5F, 0), new CubicBezier(0.75F, 0.25F, 0.9F, 1), 4, 8, 8);
    }
}
