package thebetweenlands.mixin;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.PointedDripstoneBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import thebetweenlands.common.block.terrain.BlockStalactite;

@Mixin(PointedDripstoneBlock.class)
public abstract class PointedDripstoneBlockMixin {
    @Redirect(
            method = {"isTip", "isPointedDripstoneWithDirection", "isStalactiteStartPos"},
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;is(Lnet/minecraft/world/level/block/Block;)Z")
    )
    private static boolean betweenlands$recognizeStalactite(BlockState state, Block block) {
        return state.is(block) || block == Blocks.POINTED_DRIPSTONE && state.getBlock() instanceof BlockStalactite;
    }
}
