package thebetweenlands.common.block.terrain;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import thebetweenlands.common.block.plant.HangingPlantBlock;

public class BlockHanger extends HangingPlantBlock {
    public static final MapCodec<BlockHanger> CODEC = simpleCodec(BlockHanger::new);
    public static final BooleanProperty SEEDED = BooleanProperty.create("seeded");

    public BlockHanger(Properties properties) {
        super(properties, false);
        registerDefaultState(defaultBlockState().setValue(SEEDED, false));
    }

    @Override
    protected MapCodec<BlockHanger> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(SEEDED);
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
        return world.getBlockState(pos.above()).is(BlockTags.LEAVES) || super.canSurvive(state, world, pos);
    }
}
