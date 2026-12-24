package thebetweenlands.common.block.terrain;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BlockItemStateProperties;
import net.minecraft.world.item.component.CustomModelData;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;

public class BetweenlandsLogBlock extends Block {
    public static final EnumProperty<LogAxis> AXIS = EnumProperty.create("axis", LogAxis.class);

    public BetweenlandsLogBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(AXIS, LogAxis.Y));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(AXIS);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(AXIS, switch (context.getClickedFace().getAxis()) {
            case X -> LogAxis.X;
            case Y -> LogAxis.Y;
            case Z -> LogAxis.Z;
        });
    }

    @Override
    protected BlockState rotate(BlockState state, Rotation rotation) {
        return switch (rotation) {
            case CLOCKWISE_90, COUNTERCLOCKWISE_90 -> switch (state.getValue(AXIS)) {
                case X -> state.setValue(AXIS, LogAxis.Z);
                case Z -> state.setValue(AXIS, LogAxis.X);
                default -> state;
            };
            default -> state;
        };
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement, boolean moving) {
        if (!replacement.is(this)) {
            BetweenlandsLeavesBlock.markNearbyLeaves(level, pos, 4);
        }
        super.onRemove(state, level, pos, replacement, moving);
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        return stackForState(state);
    }

    public ItemStack stackForState(BlockState state) {
        ItemStack stack = new ItemStack(this);
        if (state.getValue(AXIS) == LogAxis.NONE) {
            stack.set(DataComponents.BLOCK_STATE, BlockItemStateProperties.EMPTY.with(AXIS, LogAxis.NONE));
            stack.set(DataComponents.CUSTOM_MODEL_DATA, new CustomModelData(12));
        }
        return stack;
    }

    public enum LogAxis implements StringRepresentable {
        X("x"), Y("y"), Z("z"), NONE("none");

        private final String name;

        LogAxis(String name) {
            this.name = name;
        }

        @Override
        public String getSerializedName() {
            return name;
        }
    }

    public static final class Hearthgrove extends BetweenlandsLogBlock {
        public static final BooleanProperty TARRED = BooleanProperty.create("tarred");

        public Hearthgrove(Properties properties) {
            super(properties);
            registerDefaultState(defaultBlockState().setValue(TARRED, false));
        }

        @Override
        protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
            super.createBlockStateDefinition(builder);
            builder.add(TARRED);
        }

        @Override
        public ItemStack stackForState(BlockState state) {
            ItemStack stack = new ItemStack(this);
            boolean full = state.getValue(AXIS) == LogAxis.NONE;
            boolean tarred = state.getValue(TARRED);
            BlockItemStateProperties properties = BlockItemStateProperties.EMPTY;
            if (full) {
                properties = properties.with(AXIS, LogAxis.NONE);
            }
            if (tarred) {
                properties = properties.with(TARRED, true);
                stack.set(DataComponents.ITEM_NAME, Component.translatable(getDescriptionId() + "_tarred"));
            }
            if (full || tarred) {
                stack.set(DataComponents.BLOCK_STATE, properties);
                stack.set(DataComponents.CUSTOM_MODEL_DATA, new CustomModelData((full ? 3 : 1) + (tarred ? 4 : 0)));
            }
            return stack;
        }
    }
}
