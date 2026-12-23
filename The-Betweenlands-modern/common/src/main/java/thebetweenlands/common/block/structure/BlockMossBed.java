package thebetweenlands.common.block.structure;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.phys.BlockHitResult;
import thebetweenlands.common.registries.BlockRegistry;

public final class BlockMossBed extends BedBlock {
    public BlockMossBed(Properties properties) {
        super(DyeColor.GREEN, properties.noOcclusion());
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        if (context.getClickedFace() != Direction.UP) return null;
        BlockState state = super.getStateForPlacement(context);
        if (state == null) return null;
        Level level = context.getLevel();
        BlockPos foot = context.getClickedPos().below();
        BlockPos head = foot.relative(state.getValue(FACING));
        return level.getBlockState(foot).isFaceSturdy(level, foot, Direction.UP)
                && level.getBlockState(head).isFaceSturdy(level, head, Direction.UP) ? state : null;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.dimension().location().equals(BlockRegistry.id("betweenlands"))) {
            return super.useWithoutItem(state, level, pos, player, hit);
        }
        if (player instanceof ServerPlayer serverPlayer) {
            BlockPos head = state.getValue(PART) == BedPart.HEAD ? pos : pos.relative(state.getValue(FACING));
            serverPlayer.setRespawnPosition(level.dimension(), head, player.getYRot(), false, false);
            player.displayClientMessage(Component.translatable("chat.bed_spawn_set"), true);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    // Both halves use baked geometry. The vanilla bed entity only supplies the dye renderer.
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return null;
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }
}
