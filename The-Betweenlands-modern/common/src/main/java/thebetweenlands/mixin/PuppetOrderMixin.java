package thebetweenlands.mixin;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerPlayerGameMode;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import thebetweenlands.common.capability.recruitment.Puppeteer;
import thebetweenlands.common.item.ItemRingOfRecruitment;

@Mixin(ServerPlayerGameMode.class)
public abstract class PuppetOrderMixin {
    @Inject(method = "useItemOn", at = @At("HEAD"))
    private void betweenlands$order(ServerPlayer player, Level level, ItemStack stack, InteractionHand hand,
                                    BlockHitResult hit, CallbackInfoReturnable<InteractionResult> callback) {
        if (hand == InteractionHand.MAIN_HAND && stack.isEmpty() && !player.isSpectator()
                && !ItemRingOfRecruitment.active(player).isEmpty()) {
            Puppeteer.order(player, hit.getBlockPos().relative(hit.getDirection()));
        }
    }
}
