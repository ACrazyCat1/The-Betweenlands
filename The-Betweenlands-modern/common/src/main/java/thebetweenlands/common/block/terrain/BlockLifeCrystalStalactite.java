package thebetweenlands.common.block.terrain;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BlockItemStateProperties;
import net.minecraft.world.item.component.CustomModelData;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.PointedDripstoneBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import thebetweenlands.common.block.BetweenlandsWaterlogging;
import thebetweenlands.common.block.WaterloggableBlock;

public final class BlockLifeCrystalStalactite extends BlockStalactite implements BetweenlandsWaterlogging {
    public static final MapCodec<PointedDripstoneBlock> CODEC = simpleCodec(BlockLifeCrystalStalactite::new);
    public static final BooleanProperty ORE = BooleanProperty.create("ore");

    public BlockLifeCrystalStalactite(Properties properties) {
        super(properties.lightLevel(state -> state.getValue(ORE) ? 6 : 0));
        registerDefaultState(WaterloggableBlock.submergedDefault(defaultBlockState())
                .setValue(TIP_DIRECTION, Direction.UP).setValue(ORE, false));
    }

    @Override
    public MapCodec<PointedDripstoneBlock> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        WaterloggableBlock.addWaterType(builder);
        builder.add(ORE);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        var state = super.getStateForPlacement(context);
        return state == null ? null : WaterloggableBlock.withWater(state,
                context.getLevel().getFluidState(context.getClickedPos()));
    }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return WaterloggableBlock.containedWater(state);
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighbor,
                                     LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        var fluid = state.getFluidState();
        if (!fluid.isEmpty() && fluid.getType() != Fluids.WATER) {
            level.scheduleTick(pos, fluid.getType(), fluid.getType().getTickDelay(level));
            return super.updateShape(state.setValue(WATERLOGGED, false), direction, neighbor, level, pos, neighborPos)
                    .setValue(WATERLOGGED, true);
        }
        return super.updateShape(state, direction, neighbor, level, pos, neighborPos);
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        return state.getValue(ORE) ? oreStack(asItem()) : super.getCloneItemStack(level, pos, state);
    }

    public static ItemStack oreStack(Item item) {
        var stack = new ItemStack(item);
        stack.set(DataComponents.BLOCK_STATE, BlockItemStateProperties.EMPTY.with(ORE, true));
        stack.set(DataComponents.CUSTOM_MODEL_DATA, new CustomModelData(1));
        stack.set(DataComponents.ITEM_NAME, Component.translatable("block.thebetweenlands.life_crystal_stalactite.ore"));
        return stack;
    }
}
