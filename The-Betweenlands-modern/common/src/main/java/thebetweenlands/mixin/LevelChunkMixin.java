package thebetweenlands.mixin;

import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import thebetweenlands.common.world.gen.BetweenlandsDebugLevelSource;

@Mixin(LevelChunk.class)
abstract class LevelChunkMixin {
    @Redirect(method = "getBlockState", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;isDebug()Z"))
    private boolean betweenlands$useVanillaDebugGrid(Level level) {
        // The Betweenlands preset stores its grid in chunk sections, which also sync to clients.
        return level.isDebug() && !level.dimensionTypeRegistration().is(BetweenlandsDebugLevelSource.DIMENSION_TYPE);
    }
}
