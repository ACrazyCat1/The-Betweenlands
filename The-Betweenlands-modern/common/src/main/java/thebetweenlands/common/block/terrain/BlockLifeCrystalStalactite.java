package thebetweenlands.common.block.terrain;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import thebetweenlands.common.registries.BlockRegistry;

public final class BlockLifeCrystalStalactite extends Block {
    public static final BooleanProperty ORE = BooleanProperty.create("ore");
    private static final ResourceLocation SWAMP_WATER = BlockRegistry.id("swamp_water");

    public BlockLifeCrystalStalactite(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(ORE, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(ORE);
    }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return BuiltInRegistries.FLUID.get(SWAMP_WATER).defaultFluidState();
    }
}
