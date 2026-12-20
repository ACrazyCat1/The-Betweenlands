package thebetweenlands.mixin.client;

import net.minecraft.client.color.block.BlockColors;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.FoliageColor;
import net.minecraft.world.level.GrassColor;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import thebetweenlands.common.block.plant.BetweenlandsDoublePlantBlock;
import thebetweenlands.common.block.plant.BetweenlandsPlantBlock;
import thebetweenlands.common.block.plant.HazardousVineBlock;
import thebetweenlands.common.block.plant.SurfaceMossBlock;
import thebetweenlands.common.block.terrain.BetweenlandsLeavesBlock;

@Mixin(BlockColors.class)
abstract class BlockColorsMixin {
    @Inject(method = "createDefault", at = @At("RETURN"))
    private static void registerPlantColors(CallbackInfoReturnable<BlockColors> callback) {
        BlockColors colors = callback.getReturnValue();
        for (Block block : BuiltInRegistries.BLOCK) {
            if (block instanceof BetweenlandsPlantBlock) {
                colors.register((state, level, pos, index) ->
                        level != null && pos != null ? BiomeColors.getAverageGrassColor(level, pos) : -1, block);
            } else if (block instanceof BetweenlandsLeavesBlock || block instanceof SurfaceMossBlock moss && moss.isTinted()
                    || block instanceof HazardousVineBlock vine && vine.isPoisonous()) {
                colors.register((state, level, pos, index) -> level != null && pos != null
                        ? BiomeColors.getAverageFoliageColor(level, pos) : FoliageColor.getDefaultColor(), block);
            } else if (block instanceof BetweenlandsDoublePlantBlock) {
                colors.register((state, level, pos, index) -> level != null && pos != null
                        ? BiomeColors.getAverageGrassColor(level, pos) : GrassColor.get(0.5, 1.0), block);
            }
        }
    }
}
