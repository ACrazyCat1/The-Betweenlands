package thebetweenlands.common.world.gen.feature.structure;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.registries.BlockRegistry;

public enum SurfaceType {
    DIRT, MIXED_GROUND, MIXED_GROUND_OR_REPLACEABLE, UNDERGROUND, WATER;

    private static final TagKey<net.minecraft.world.level.block.Block> DIRT_BLOCKS = tag("structure_dirt");
    private static final TagKey<net.minecraft.world.level.block.Block> GROUND_BLOCKS = tag("structure_ground");
    private static final TagKey<net.minecraft.world.level.block.Block> UNDERGROUND_BLOCKS = tag("structure_underground");

    public boolean matches(BlockState state) {
        return switch (this) {
            case DIRT -> state.is(DIRT_BLOCKS);
            case MIXED_GROUND -> state.is(GROUND_BLOCKS);
            case MIXED_GROUND_OR_REPLACEABLE -> state.is(GROUND_BLOCKS) || state.canBeReplaced();
            case UNDERGROUND -> state.is(UNDERGROUND_BLOCKS);
            case WATER -> state.getFluidState().is(FluidTags.WATER);
        };
    }

    private static TagKey<net.minecraft.world.level.block.Block> tag(String name) {
        return TagKey.create(Registries.BLOCK, BlockRegistry.id(name));
    }
}
