package thebetweenlands.mixin.client;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.client.RecruitmentParticle;

@Mixin(Player.class)
abstract class RecruitmentPlayerMixin {
    @Inject(method = "tick", at = @At("TAIL"))
    private void betweenlands$activate(CallbackInfo callback) {
        Player player = (Player) (Object) this;
        if (player.level() instanceof ClientLevel level) RecruitmentParticle.activate(player, level);
    }
}
