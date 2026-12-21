package thebetweenlands.mixin.client;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import thebetweenlands.client.PlantParticles;
import thebetweenlands.common.entity.mobs.EntityGecko;
import thebetweenlands.common.registries.BlockRegistry;

@Mixin(BlockBehaviour.BlockStateBase.class)
abstract class ClientPlantCollisionMixin {
    @Shadow protected abstract BlockState asState();

    @Inject(method = "entityInside", at = @At("TAIL"))
    private void playBushRustle(Level level, BlockPos pos, Entity entity, CallbackInfo callback) {
        if (level instanceof ClientLevel clientLevel) {
            PlantParticles.rustle(clientLevel, entity, asState());
        }
    }

    @Inject(method = "triggerEvent", at = @At("HEAD"), cancellable = true)
    private void playGeckoBushRustle(Level level, BlockPos pos, int event, int leaves, CallbackInfoReturnable<Boolean> callback) {
        if (level instanceof ClientLevel clientLevel && event == EntityGecko.BUSH_RUSTLE_EVENT
                && BuiltInRegistries.BLOCK.getKey(asState().getBlock()).equals(BlockRegistry.id("weedwood_bush"))) {
            PlantParticles.spawnBushLeaves(clientLevel, pos, leaves);
            callback.setReturnValue(true);
        }
    }
}
