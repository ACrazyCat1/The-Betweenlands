package thebetweenlands.mixin.client;

import net.minecraft.client.color.block.BlockColors;
import net.minecraft.client.color.item.ItemColors;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import thebetweenlands.common.registries.BlockRegistry;

@Mixin(ItemColors.class)
abstract class ItemColorsMixin {
    @Inject(method = "createDefault", at = @At("RETURN"))
    private static void registerSwampGrassColor(BlockColors blockColors, CallbackInfoReturnable<ItemColors> callback) {
        Block swampGrass = BuiltInRegistries.BLOCK.get(BlockRegistry.id("swamp_grass"));
        callback.getReturnValue().register((stack, index) ->
                blockColors.getColor(swampGrass.defaultBlockState(), null, null, index), swampGrass);
    }
}
