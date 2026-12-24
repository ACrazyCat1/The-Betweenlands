package thebetweenlands.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.client.handler.equipment.EquipmentScreen;
import thebetweenlands.client.network.RecruitmentKeys;
import thebetweenlands.common.capability.equipment.EquipmentInventory;
import thebetweenlands.common.capability.recruitment.RecruitmentData;
import thebetweenlands.common.entity.mobs.EntityChiromawTame;
import thebetweenlands.common.network.serverbound.PlayerActionPayload.Action;
import thebetweenlands.common.network.serverbound.PlayerActionPayload;

@Mixin(LocalPlayer.class)
abstract class PlayerInputMixin {
    @Unique private boolean betweenlands$jumpHeld;
    @Unique private boolean betweenlands$ringHeld;
    @Unique private boolean betweenlands$secondaryHeld;
    @Unique private boolean betweenlands$useHeld;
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
        boolean secondary = RecruitmentKeys.SECONDARY.isDown() && !betweenlands$secondaryHeld;
        betweenlands$secondaryHeld = RecruitmentKeys.SECONDARY.isDown();
        var client = Minecraft.getInstance();
        boolean use = client.options.keyUse.isDown() && client.screen == null;
        var equipment = EquipmentInventory.of(player);
        if (!use && (betweenlands$useHeld && !equipment.recruitmentRing().isEmpty()
                || RecruitmentData.of(player).betweenlands$recruitment().contains("target"))) {
            new PlayerActionPayload(Action.CANCEL_RECRUITMENT, -1).send();
        }
        betweenlands$useHeld = use;
        if (client.screen != null || player.isSpectator() || !player.isAlive()) return;
        if (RecruitmentKeys.MENU.consumeClick()) {
            client.setScreen(new EquipmentScreen());
            return;
        }
        if (ring && !equipment.ring(0).isEmpty()) new PlayerActionPayload(Action.USE_RING, -1).send();
        if (secondary && !equipment.ring(1).isEmpty()) new PlayerActionPayload(Action.USE_SECONDARY_RING, -1).send();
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
