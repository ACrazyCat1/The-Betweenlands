package thebetweenlands.common.block.container;

import net.minecraft.core.BlockPos;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import thebetweenlands.common.block.VariantBlock;
import thebetweenlands.common.block.WaterloggableBlock;
import thebetweenlands.common.tile.TileEntityStation;

public interface BlockStation extends EntityBlock {
    BooleanProperty INVISIBLE = BooleanProperty.create("invisible");

    @Override
    default BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return state.getOptionalValue(INVISIBLE).orElse(false) ? null : new TileEntityStation(pos, state);
    }

    @Override
    default <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide || !TileEntityStation.ticks(state)) return null;
        return (world, pos, block, entity) -> {
            if (entity instanceof TileEntityStation station) station.tick();
        };
    }

    static InteractionResult open(BlockState state, Level level, BlockPos pos, Player player) {
        if (state.getOptionalValue(INVISIBLE).orElse(false)) pos = pos.below();
        if (!(level.getBlockEntity(pos) instanceof TileEntityStation station)) return InteractionResult.PASS;
        if (station.hasTank() && player.isShiftKeyDown()) return InteractionResult.PASS;
        if (!level.isClientSide && !player.isSpectator() && !station.transferBucket(player)) player.openMenu(station);
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    static void drop(BlockState state, Level level, BlockPos pos, BlockState next) {
        if (!level.isClientSide && !state.is(next.getBlock()) && level.getBlockEntity(pos) instanceof TileEntityStation station) {
            station.discardAlternativeOutput();
            Containers.dropContents(level, pos, station.contents());
        }
    }

    class Dry extends Block implements BlockStation {
        private Dry(Properties properties) {
            super(properties);
            registerDefaultState(VariantBlock.initial(defaultBlockState()));
        }

        @Override
        public BlockState getStateForPlacement(BlockPlaceContext context) {
            return VariantBlock.orient(defaultBlockState(), context);
        }

        @Override
        protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
            return open(state, level, pos, player);
        }

        @Override
        protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState next, boolean moving) {
            drop(state, level, pos, next);
            super.onRemove(state, level, pos, next, moving);
        }
    }

    static Block dry(Properties properties, Property<?>... fields) {
        return new Dry(properties) {
            @Override
            protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
                builder.add(fields);
            }
        };
    }

    class Wet extends WaterloggableBlock implements BlockStation {
        private Wet(Properties properties) {
            super(properties.noOcclusion(), false);
            registerDefaultState(VariantBlock.initial(defaultBlockState()));
        }

        @Override
        public BlockState getStateForPlacement(BlockPlaceContext context) {
            var state = super.getStateForPlacement(context);
            return state == null ? null : VariantBlock.orient(state, context);
        }

        @Override
        protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
            return open(state, level, pos, player);
        }

        @Override
        protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState next, boolean moving) {
            drop(state, level, pos, next);
            super.onRemove(state, level, pos, next, moving);
        }
    }

    static Block wet(Properties properties, VoxelShape shape, Property<?>... fields) {
        return new Wet(properties) {
            @Override
            protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
                super.createBlockStateDefinition(builder);
                builder.add(fields);
            }

            @Override
            protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
                return shape;
            }
        };
    }
}
