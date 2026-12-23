package thebetweenlands.mixin;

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
        betweenlands$puppeteer.tick((ServerPlayer) (Object) this);
    }
}
