package thebetweenlands.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import thebetweenlands.common.world.event.BLEnvironmentEventRegistry;

public final class BlockBauble extends WaterloggableBlock {
    public static final IntegerProperty COLOR = IntegerProperty.create("color", 0, 7);
    public static final BooleanProperty DIAGONAL = BooleanProperty.create("diagonal");
    private static final int[] COLORS = {0xFFFF0000, 0xFF00FF00, 0xFF0000FF, 0xFFFFFF00,
            0xFF00FFFF, 0xFFFF00FF, 0xFFFF60CC, 0xFF30FFAA};
    private static final VoxelShape SHAPE = box(4, 0, 4, 12, 16, 12);

    public BlockBauble(Properties properties) {
        super(properties.noOcclusion().randomTicks().noLootTable().lightLevel(state -> 15), false);
        registerDefaultState(defaultBlockState().setValue(COLOR, 0).setValue(DIAGONAL, false));
    }

    public static int tint(BlockState state) {
        return COLORS[state.getValue(COLOR)];
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(COLOR, DIAGONAL);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        var support = level.getBlockState(pos.above());
        return support.is(BlockTags.LEAVES) || support.isFaceSturdy(level, pos.above(), Direction.DOWN);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!BLEnvironmentEventRegistry.isWinter(level)) level.removeBlock(pos, false);
    }

    @Override
    public void playerDestroy(Level level, Player player, BlockPos pos, BlockState state, BlockEntity tile, ItemStack tool) {
        super.playerDestroy(level, player, pos, state, tile, tool);
        if (level instanceof ServerLevel server) {
            if (tool.is(Items.SHEARS)) popResource(level, pos, new ItemStack(this));
            else ExperienceOrb.award(server, Vec3.atCenterOf(pos), 1);
        }
    }
}
