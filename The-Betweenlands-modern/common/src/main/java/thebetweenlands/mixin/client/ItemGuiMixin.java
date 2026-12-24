package thebetweenlands.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import thebetweenlands.client.gui.GuiItemNaming;
import thebetweenlands.client.gui.GuiLorePage;
import thebetweenlands.common.item.LegacyItem;
import thebetweenlands.common.network.serverbound.PlayerActionPayload;
import thebetweenlands.common.registries.ItemRegistry;

@Mixin(MultiPlayerGameMode.class)
abstract class ItemGuiMixin {
    @Inject(method = "useItem", at = @At("RETURN"), cancellable = true)
    private void betweenlands$openPage(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> result) {
        if (result.getReturnValue() != InteractionResult.PASS || player.isSpectator()) return;
        var stack = player.getItemInHand(hand);
        if (player.getCooldowns().isOnCooldown(stack.getItem())) return;
        if (stack.is(ItemRegistry.LORE_SCRAP.get()) && stack.getItem() instanceof LegacyItem item
                && LegacyItem.metadata(stack) >= 0 && LegacyItem.metadata(stack) < item.variants().size()) {
            Minecraft.getInstance().setScreen(new GuiLorePage(stack));
        } else if (player.isShiftKeyDown() && PlayerActionPayload.canRename(stack)) {
            Minecraft.getInstance().setScreen(new GuiItemNaming(hand, stack.getHoverName()));
        } else {
            return;
        }
        result.setReturnValue(InteractionResult.SUCCESS);
    }
}
