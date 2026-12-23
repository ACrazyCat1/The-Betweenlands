package thebetweenlands.common.block;

import java.util.Locale;
import java.util.function.Function;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import static net.minecraft.world.level.block.state.properties.BlockStateProperties.*;

public final class VariantBlock {
    private VariantBlock() {}

    public enum Color implements StringRepresentable {
        DULL_LAVENDER, MAROON, SHADOW_GREEN, CAMELOT_MAGENTA, SAFFRON, CARIBBEAN_GREEN,
        VIVID_TANGERINE, CHAMPAGNE, RAISIN_BLACK, PEWTER_GREY, SUSHI_GREEN, ELM_CYAN,
        MIDNIGHT_PURPLE, LAVENDER_BLUE, BROWN_RUST, CADMIUM_GREEN;

        public String getSerializedName() {
            return name().toLowerCase(Locale.ROOT);
        }
    }

    public enum Frame implements StringRepresentable {
        BOTTOM, TOP, SIDE_LEFT, SIDE_RIGHT, CORNER_BOTTOM_LEFT, CORNER_BOTTOM_RIGHT,
        CORNER_TOP_LEFT, CORNER_TOP_RIGHT;

        public String getSerializedName() {
            return name().toLowerCase(Locale.ROOT);
        }
    }

    public enum Crystal implements StringRepresentable {
        GREEN, ORANGE;

        public String getSerializedName() {
            return name().toLowerCase(Locale.ROOT);
        }
    }

    public enum PillarAxis implements StringRepresentable {
        Y, X, Z, NONE;

        public String getSerializedName() {
            return name().toLowerCase(Locale.ROOT);
        }
    }

    public static final EnumProperty<PillarAxis> PILLAR = EnumProperty.create("axis", PillarAxis.class);
    public static final EnumProperty<Crystal> CRYSTAL = EnumProperty.create("type", Crystal.class);
    public static final EnumProperty<Color> COLOR = EnumProperty.create("color", Color.class);
    public static final DirectionProperty TORCH = DirectionProperty.create("facing", d -> d != Direction.DOWN);
    public static final BooleanProperty ON_WALL = BooleanProperty.create("on_wall");
    public static final BooleanProperty STANDS = BooleanProperty.create("has_stands");
    public static final IntegerProperty TURN = IntegerProperty.create("rotation", 0, 7);

    private static BlockState initial(BlockState state) {
        for (Property<?> property : state.getProperties()) {
            if (property instanceof BooleanProperty flag) {
                state = state.setValue(flag, flag == ENABLED || flag == STANDS || flag.getName().startsWith("is_"));
            }
        }
        if (state.hasProperty(BED_PART)) state = state.setValue(BED_PART, BedPart.FOOT);
        if (state.hasProperty(TORCH)) state = state.setValue(TORCH, Direction.UP);
        if (state.hasProperty(FACING)) state = state.setValue(FACING, Direction.UP);
        if (state.hasProperty(HALF)) state = state.setValue(HALF, Half.BOTTOM);
        return state;
    }

    private static BlockState orient(BlockState state, BlockPlaceContext context) {
        Direction face = context.getClickedFace();
        if (state.hasProperty(HORIZONTAL_FACING)) {
            state = state.setValue(HORIZONTAL_FACING, context.getHorizontalDirection().getOpposite());
        }
        if (state.hasProperty(ON_WALL)) {
            boolean wall = face.getAxis().isHorizontal();
            return state.setValue(ON_WALL, wall)
                    .setValue(HORIZONTAL_FACING, wall ? face.getOpposite() : context.getHorizontalDirection());
        }
        if (state.hasProperty(STANDS)) {
            BlockPos below = context.getClickedPos().below();
            state = state.setValue(STANDS, context.getLevel().getBlockState(below).isFaceSturdy(context.getLevel(), below, Direction.UP));
        }
        if (state.hasProperty(FACING_HOPPER)) {
            state = state.setValue(FACING_HOPPER, face.getAxis().isVertical() ? Direction.DOWN : face.getOpposite());
        }
        if (state.hasProperty(TORCH)) return face == Direction.DOWN ? null : state.setValue(TORCH, face);
        if (state.hasProperty(FACING)) return state.setValue(FACING, face);
        if (state.hasProperty(PILLAR)) return state.setValue(PILLAR, PillarAxis.valueOf(face.getAxis().name()));
        if (state.hasProperty(HANGING)) state = state.setValue(HANGING, face == Direction.DOWN);
        if (state.hasProperty(TURN)) {
            BlockPos above = context.getClickedPos().above();
            return state.setValue(TURN, Math.round(context.getRotation() / 45) & 7)
                    .setValue(HANGING, face == Direction.DOWN || context.getLevel().getBlockState(above)
                            .isFaceSturdy(context.getLevel(), above, Direction.DOWN));
        }
        if (state.hasProperty(ROTATION_16)) state = state.setValue(ROTATION_16, Math.round(context.getRotation() / 22.5F + 8) & 15);
        return state;
    }

    // State definitions are built inside Block's constructor, before instance fields are initialized.
    public static Block dry(Properties properties, Property<?>... fields) {
        return new Block(properties) {
            { registerDefaultState(initial(defaultBlockState())); }

            @Override
            protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
                builder.add(fields);
            }

            @Override
            public BlockState getStateForPlacement(BlockPlaceContext context) {
                return orient(defaultBlockState(), context);
            }
        };
    }

    public static Block wet(Properties properties, VoxelShape shape, Property<?>... fields) {
        return wet(properties, state -> shape, fields);
    }

    public static Block wet(Properties properties, Function<BlockState, VoxelShape> shape, Property<?>... fields) {
        return new WaterloggableBlock(properties.noOcclusion(), false) {
            { registerDefaultState(initial(defaultBlockState())); }

            @Override
            protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
                super.createBlockStateDefinition(builder);
                builder.add(fields);
            }

            @Override
            public BlockState getStateForPlacement(BlockPlaceContext context) {
                BlockState state = super.getStateForPlacement(context);
                return state == null ? null : orient(state, context);
            }

            @Override
            protected BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
                                             LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
                if (side == Direction.DOWN && state.hasProperty(STANDS)) {
                    state = state.setValue(STANDS, neighbor.isFaceSturdy(level, neighborPos, Direction.UP));
                }
                if (side == Direction.UP && state.hasProperty(TURN)) {
                    state = state.setValue(HANGING, neighbor.isFaceSturdy(level, neighborPos, Direction.DOWN));
                }
                return super.updateShape(state, side, neighbor, level, pos, neighborPos);
            }

            @Override
            protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
                return shape.apply(state);
            }
        };
    }

    public static class Pane extends IronBarsBlock implements BetweenlandsWaterlogging {
        public Pane(Properties properties) {
            super(properties.noOcclusion());
        }

        @Override
        protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
            super.createBlockStateDefinition(builder);
            WaterloggableBlock.addWaterType(builder);
        }

        @Override
        public BlockState getStateForPlacement(BlockPlaceContext context) {
            return fill(super.getStateForPlacement(context), context);
        }

        @Override
        protected FluidState getFluidState(BlockState state) {
            return WaterloggableBlock.containedWater(state);
        }

        @Override
        protected BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
                                         LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
            scheduleWater(state, level, pos);
            return super.updateShape(state, side, neighbor, level, pos, neighborPos);
        }
    }

    public static final class Stairs extends StairBlock implements BetweenlandsWaterlogging {
        public Stairs(BlockState base, Properties properties) {
            super(base, properties);
        }

        @Override
        protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
            super.createBlockStateDefinition(builder);
            WaterloggableBlock.addWaterType(builder);
        }

        @Override
        public BlockState getStateForPlacement(BlockPlaceContext context) {
            return fill(super.getStateForPlacement(context), context);
        }

        @Override
        protected FluidState getFluidState(BlockState state) {
            return WaterloggableBlock.containedWater(state);
        }

        @Override
        protected BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
                                         LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
            scheduleWater(state, level, pos);
            return super.updateShape(state, side, neighbor, level, pos, neighborPos);
        }
    }

    private static BlockState fill(BlockState state, BlockPlaceContext context) {
        FluidState fluid = context.getLevel().getFluidState(context.getClickedPos());
        if (!fluid.isEmpty() && (!fluid.isSource() || !WaterloggableBlock.supportsWater(fluid))) return null;
        return WaterloggableBlock.withWater(state, fluid);
    }

    private static void scheduleWater(BlockState state, LevelAccessor level, BlockPos pos) {
        FluidState fluid = state.getFluidState();
        if (!fluid.isEmpty()) level.scheduleTick(pos, fluid.getType(), fluid.getType().getTickDelay(level));
    }
}
