package thebetweenlands.mixin.client;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.client.PlantParticles;

@Mixin(ClientLevel.class)
abstract class ClientPlantAnimationMixin {
    @Inject(method = "doAnimateTick", at = @At("TAIL"))
    private void animateBetweenlandsPlants(int x, int y, int z, int radius, RandomSource random, Block marker,
                                          BlockPos.MutableBlockPos pos, CallbackInfo callback) {
        ClientLevel level = (ClientLevel) (Object) this;
        PlantParticles.animate(level, pos, level.getBlockState(pos), random);
    }
}
