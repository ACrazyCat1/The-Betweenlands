package thebetweenlands.common.block.plant;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import thebetweenlands.common.registries.BlockRegistry;

public final class BlockUnderwaterDecoration extends Block {
    private static final ResourceLocation SWAMP_WATER = BlockRegistry.id("swamp_water");

    public BlockUnderwaterDecoration(Properties properties) {
        super(properties.noCollission());
    }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return BuiltInRegistries.FLUID.get(SWAMP_WATER).defaultFluidState();
    }
}
