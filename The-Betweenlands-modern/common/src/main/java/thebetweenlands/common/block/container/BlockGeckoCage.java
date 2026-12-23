package thebetweenlands.common.block.container;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.BlockHitResult;
import thebetweenlands.common.item.ItemCritter;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.EntityRegistry;
import thebetweenlands.common.tile.TileEntityGeckoCage;

public final class BlockGeckoCage extends Block implements EntityBlock {
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;

    public BlockGeckoCage(Properties properties) {
        super(properties.noOcclusion().strength(2, 5));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public TileEntityGeckoCage newBlockEntity(BlockPos pos, BlockState state) {
        return new TileEntityGeckoCage(pos, state);
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.ENTITYBLOCK_ANIMATED;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    protected BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        return rotate(state, mirror.getRotation(state.getValue(FACING)));
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
            Player player, InteractionHand hand, BlockHitResult hit) {
        if (stack.isEmpty() || player.isShiftKeyDown()
                || !(level.getBlockEntity(pos) instanceof TileEntityGeckoCage cage)) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        if (stack.getItem() instanceof ItemCritter) {
            if (cage.usages() > 0) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
            if (!level.isClientSide) {
                cage.setGecko((int) ItemCritter.health(stack), stack.get(DataComponents.CUSTOM_NAME));
                stack.consume(1, player);
            }
        } else if (stack.is(BuiltInRegistries.ITEM.get(BlockRegistry.id("sap_spit")))
                && cage.usages() > 0 && cage.usages() < 12) {
            if (!level.isClientSide) {
                cage.setGecko(12, cage.geckoName());
                stack.consume(1, player);
            } else {
                var random = level.random;
                for (int i = 0; i < 7; i++) {
                    level.addParticle(ParticleTypes.HEART, pos.getX() + random.nextFloat(),
                            pos.getY() + random.nextFloat(), pos.getZ() + random.nextFloat(),
                            random.nextGaussian() * 0.02, random.nextGaussian() * 0.02, random.nextGaussian() * 0.02);
                }
            }
        } else {
            if (!level.isClientSide) player.displayClientMessage(Component.translatable(cage.usages() > 0
                    ? "chat.aspect.discovery.book.none" : "chat.aspect.discovery.gecko.none"), true);
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        return ItemInteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (!level.isClientSide && level.getBlockEntity(pos) instanceof TileEntityGeckoCage cage && cage.usages() > 0) {
            var gecko = EntityRegistry.gecko().create(level);
            if (gecko != null) {
                gecko.setHealth(cage.usages());
                gecko.setCustomName(cage.geckoName());
                gecko.moveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 0, 0);
                level.addFreshEntity(gecko);
                gecko.playAmbientSound();
            }
        }
        return super.playerWillDestroy(level, pos, state, player);
    }
}
