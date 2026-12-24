package thebetweenlands.mixin;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.common.capability.recruitment.Puppeteer;

@Mixin(ServerPlayer.class)
public abstract class PuppeteerMixin implements Puppeteer.Holder {
    @Unique private final Puppeteer betweenlands$puppeteer = new Puppeteer();

    @Override
    public Puppeteer betweenlands$puppeteer() {
        return betweenlands$puppeteer;
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void betweenlands$recruit(CallbackInfo callback) {
        ServerPlayer player = (ServerPlayer) (Object) this;
        betweenlands$puppeteer.tick(player);
        betweenlands$puppeteer.sync(player);
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void betweenlands$saveShield(CompoundTag tag, CallbackInfo callback) {
        tag.putInt("thebetweenlands:shieldActiveData", betweenlands$puppeteer.shield().faces());
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void betweenlands$loadShield(CompoundTag tag, CallbackInfo callback) {
        betweenlands$puppeteer.shield().restore(tag.getInt("thebetweenlands:shieldActiveData"));
    }
}
