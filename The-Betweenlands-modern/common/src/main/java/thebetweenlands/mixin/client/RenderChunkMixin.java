package thebetweenlands.mixin.client;

import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import thebetweenlands.common.world.gen.BetweenlandsDebugLevelSource;

@Mixin(targets = "net.minecraft.client.renderer.chunk.RenderChunk")
abstract class RenderChunkMixin {
    @Redirect(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;isDebug()Z"))
    private boolean betweenlands$useVanillaDebugGrid(Level level) {
        // The renderer snapshots the chunk sections and has its own vanilla debug grid lookup.
        return BetweenlandsDebugLevelSource.usesVanillaDebugGrid(level);
    }
}
