package thebetweenlands.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.client.network.RecruitmentKeys;
import thebetweenlands.common.entity.mobs.EntityChiromawTame;
import thebetweenlands.common.item.ItemRingOfRecruitment;
import thebetweenlands.common.network.serverbound.PlayerActionPayload;
import thebetweenlands.common.network.serverbound.PlayerActionPayload.Action;

@Mixin(LocalPlayer.class)
abstract class PlayerInputMixin {
    @Unique private boolean betweenlands$jumpHeld;
    @Unique private boolean betweenlands$ringHeld;
    @Unique private boolean betweenlands$startedGrounded;

    @Inject(method = "aiStep", at = @At("HEAD"))
    private void betweenlands$beforeMovement(CallbackInfo callback) {
        betweenlands$startedGrounded = ((LocalPlayer) (Object) this).onGround();
    }

    @Inject(method = "aiStep", at = @At("TAIL"))
    private void betweenlands$actions(CallbackInfo callback) {
        LocalPlayer player = (LocalPlayer) (Object) this;
        boolean jump = player.input.jumping;
        boolean pressed = jump && !betweenlands$jumpHeld;
        betweenlands$jumpHeld = jump;
        boolean ring = RecruitmentKeys.USE_RING.isDown() && !betweenlands$ringHeld;
        betweenlands$ringHeld = RecruitmentKeys.USE_RING.isDown();
        if (Minecraft.getInstance().screen != null || player.isSpectator() || !player.isAlive()) return;
        if (ring && player.getOffhandItem().getItem() instanceof ItemRingOfRecruitment) {
            new PlayerActionPayload(Action.USE_RING, -1).send();
        }
        if (pressed && !betweenlands$startedGrounded && !player.onGround()) {
            for (var passenger : player.getPassengers()) {
                if (passenger instanceof EntityChiromawTame pet && pet.doubleJump(player)) {
                    new PlayerActionPayload(Action.DOUBLE_JUMP, pet.getId()).send();
                    break;
                }
            }
        }
    }
}
