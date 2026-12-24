package thebetweenlands.common.block.misc;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import thebetweenlands.common.capability.mud_walker.MudWalkerCapability;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class BlockSludge extends Block {
    private static final VoxelShape BOUNDS = Block.box(0, 0, 0, 16, 2, 16);

    public BlockSludge(Properties properties) {
        super(properties.noCollission().noOcclusion());
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return BOUNDS;
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return level.getBlockState(pos.below()).isFaceSturdy(level, pos.below(), Direction.UP);
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction side, BlockState neighbor, LevelAccessor level, BlockPos pos, BlockPos other) {
        return side == Direction.DOWN && !state.canSurvive(level, pos) ? Blocks.AIR.defaultBlockState() : state;
    }

    public void generateBlockTemporary(Level level, BlockPos pos) {
        if (level.isEmptyBlock(pos) && defaultBlockState().canSurvive(level, pos)
                && level.setBlockAndUpdate(pos, defaultBlockState())) level.scheduleTick(pos, this, 1200);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        level.removeBlock(pos, false);
    }

    @Override
    protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
        if (entity instanceof Player player && MudWalkerCapability.of(player).isActive()) return;
        if (entity.onGround() && !BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()).getNamespace().equals("thebetweenlands")) {
            entity.makeStuckInBlock(state, new Vec3(0.25, 0.05, 0.25));
        }
    }
}
