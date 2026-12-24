package thebetweenlands.common.block.container;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.mobs.EntityAshSprite;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.tile.TileEntityLootVessel;

public class BlockMudBrickAlcove extends Block implements EntityBlock {
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;
    public static final BooleanProperty HAS_URN = BooleanProperty.create("urn");

    public BlockMudBrickAlcove(Properties properties) {
        super(properties.strength(0.4F));
        registerDefaultState(defaultBlockState().setValue(FACING, Direction.NORTH).setValue(HAS_URN, true));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, HAS_URN);
    }

    @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) { return new TileEntityLootVessel(pos, state); }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override protected BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override protected BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

    @Override
    protected void attack(BlockState state, Level level, BlockPos pos, Player player) {
        if (level.isClientSide || !state.getValue(HAS_URN)) return;
        Vec3 eye = player.getEyePosition();
        var hit = AABB.clip(java.util.List.of(new AABB(BlockPos.ZERO)), eye, eye.add(player.getLookAngle().scale(10)), pos);
        if (hit == null || hit.getDirection() != state.getValue(FACING)) return;
        BlockPos front = pos.relative(hit.getDirection());
        emptyUrn(state, level, pos, player);
        if (level.random.nextInt(3) == 0 && BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("ash_sprite")).create(level) instanceof EntityAshSprite sprite) {
            sprite.setPos(Vec3.atBottomCenterOf(front));
            sprite.setBoundOrigin(front);
            level.addFreshEntity(sprite);
        }
        level.playSound(null, pos, state.getSoundType().getBreakSound(), SoundSource.BLOCKS, 0.5F, 1);
    }

    public void emptyUrn(BlockState state, Level level, BlockPos pos, Player player) {
        if (!state.getValue(HAS_URN)) return;
        if (level.getBlockEntity(pos) instanceof TileEntityLootVessel vessel) {
            vessel.unpackLootTable(player);
            Containers.dropContents(level, pos.relative(state.getValue(FACING)), vessel);
        }
        level.levelEvent(2001, pos, Block.getId(state));
        level.setBlock(pos, state.setValue(HAS_URN, false), 2);
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement, boolean moving) {
        if (!level.isClientSide && !state.is(replacement.getBlock()) && level.getBlockEntity(pos) instanceof TileEntityLootVessel vessel)
            Containers.dropContents(level, pos, vessel);
        super.onRemove(state, level, pos, replacement, moving);
    }
}
