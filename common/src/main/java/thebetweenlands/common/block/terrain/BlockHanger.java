package thebetweenlands.common.block.terrain;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BlockItemStateProperties;
import net.minecraft.world.item.component.CustomModelData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import thebetweenlands.common.block.plant.HangingPlantBlock;
import thebetweenlands.common.registries.BlockRegistry;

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

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (random.nextInt(16) == 0 && state.getValue(CAN_GROW) && level.isEmptyBlock(pos.below())) {
            level.setBlockAndUpdate(pos.below(), defaultBlockState());
        }
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
                                               Player player, InteractionHand hand, BlockHitResult hit) {
        if (state.getValue(SEEDED) || !BuiltInRegistries.ITEM.getKey(stack.getItem()).equals(BlockRegistry.id("middle_fruit"))) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        if (!level.isClientSide) {
            level.setBlockAndUpdate(pos, state.setValue(SEEDED, true).setValue(CAN_GROW, true));
            level.playSound(null, pos, SoundEvents.GRASS_PLACE, SoundSource.BLOCKS, 1, 1);
            stack.shrink(1);
        }
        return ItemInteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        ItemStack stack = new ItemStack(this);
        if (state.getValue(SEEDED)) {
            stack.set(DataComponents.BLOCK_STATE, BlockItemStateProperties.EMPTY.with(SEEDED, true));
            stack.set(DataComponents.CUSTOM_MODEL_DATA, new CustomModelData(3));
        }
        return stack;
    }
}
