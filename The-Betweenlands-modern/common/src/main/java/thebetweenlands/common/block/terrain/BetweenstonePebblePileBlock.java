package thebetweenlands.common.block.terrain;

import java.util.Locale;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import thebetweenlands.common.block.WaterloggableBlock;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.WorldgenRegistry;

public final class BetweenstonePebblePileBlock extends WaterloggableBlock {
    public static final EnumProperty<PileType> PILE_TYPE = EnumProperty.create("pile_type", PileType.class);
    private static final VoxelShape SMALL = box(4, 0, 4, 12, 3, 12);
    private static final VoxelShape MEDIUM = box(3, 0, 3, 13, 3, 13);
    private static final VoxelShape LARGE = box(2, 0, 2, 14, 3, 14);

    public BetweenstonePebblePileBlock(Properties properties, boolean legacyUnderwater) {
        super(properties.noCollission().noOcclusion(), legacyUnderwater);
        registerDefaultState(defaultBlockState().setValue(PILE_TYPE, PileType.ONE));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(PILE_TYPE);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        var state = super.getStateForPlacement(context);
        var block = WorldgenRegistry.block("betweenstone_pebble_pile");
        return state == null ? null : withWater(block.defaultBlockState(), state.getFluidState())
                .setValue(PILE_TYPE, context.getLevel().random.nextBoolean() ? PileType.ONE_PLANT : PileType.ONE);
    }

    public static BlockState generatedState(BlockState state, RandomSource random) {
        var types = PileType.values();
        int index = random.nextInt(types.length + 1);
        return state.setValue(PILE_TYPE, index == types.length ? PileType.ONE : types[index]);
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        var below = pos.below();
        return level.getBlockState(below).isFaceSturdy(level, below, Direction.UP);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return switch (state.getValue(PILE_TYPE).count()) {
            case 3 -> MEDIUM;
            case 4 -> LARGE;
            default -> SMALL;
        };
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        return new ItemStack(BuiltInRegistries.ITEM.get(BlockRegistry.id("betweenstone_pebble")));
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
                                               Player player, InteractionHand hand, BlockHitResult hit) {
        var type = state.getValue(PILE_TYPE);
        if (stack.isEmpty()) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        if (!stack.is(BuiltInRegistries.ITEM.get(BlockRegistry.id("betweenstone_pebble")))) {
            return ItemInteractionResult.SKIP_DEFAULT_BLOCK_INTERACTION;
        }
        if (type.count() == 4) {
            return ItemInteractionResult.FAIL;
        }
        if (!level.isClientSide) {
            level.setBlockAndUpdate(pos, canonicalState(state, PileType.values()[type.ordinal() + 1]));
            stack.shrink(1);
        }
        return ItemInteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!player.getMainHandItem().isEmpty()) {
            return InteractionResult.PASS;
        }
        if (!level.isClientSide) {
            var type = state.getValue(PILE_TYPE);
            var pebble = new ItemEntity(level, pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5,
                    getCloneItemStack(level, pos, state), 0, 0, 0);
            level.addFreshEntity(pebble);
            level.setBlockAndUpdate(pos, type.count() == 1 ? state.getFluidState().createLegacyBlock()
                    : canonicalState(state, PileType.values()[type.ordinal() - 1]));
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    private static BlockState canonicalState(BlockState state, PileType type) {
        return withWater(WorldgenRegistry.block("betweenstone_pebble_pile").defaultBlockState(), state.getFluidState())
                .setValue(PILE_TYPE, type);
    }

    public enum PileType implements StringRepresentable {
        ONE, TWO, THREE, FOUR, ONE_PLANT, TWO_PLANT, THREE_PLANT, FOUR_PLANT;

        public int count() {
            return ordinal() % 4 + 1;
        }

        @Override
        public String getSerializedName() {
            return name().toLowerCase(Locale.ROOT);
        }
    }
}
