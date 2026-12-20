package thebetweenlands.fabric;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.renderer.RenderType;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandlerRegistry;
import net.fabricmc.fabric.api.client.render.fluid.v1.SimpleFluidRenderHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.material.FluidState;
import thebetweenlands.client.SwampWaterColors;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.LadderBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import thebetweenlands.common.block.plant.BetweenlandsDoublePlantBlock;
import thebetweenlands.common.block.plant.BetweenlandsPlantBlock;
import thebetweenlands.common.block.plant.FallenLeavesBlock;
import thebetweenlands.common.block.plant.HangingPlantBlock;
import thebetweenlands.common.block.plant.HazardousVineBlock;
import thebetweenlands.common.block.plant.HollowLogBlock;
import thebetweenlands.common.block.plant.SurfaceMossBlock;
import thebetweenlands.common.block.terrain.BetweenlandsLeavesBlock;
import thebetweenlands.common.registries.BlockRegistry;

public final class BetweenlandsFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        var still = BuiltInRegistries.FLUID.get(BlockRegistry.id("swamp_water"));
        var flowing = BuiltInRegistries.FLUID.get(BlockRegistry.id("flowing_swamp_water"));
        FluidRenderHandlerRegistry.INSTANCE.register(still, flowing,
                new SimpleFluidRenderHandler(SwampWaterColors.STILL, SwampWaterColors.FLOW) {
                    @Override
                    public int getFluidColor(BlockAndTintGetter world, BlockPos pos, FluidState state) {
                        return SwampWaterColors.tint(world, pos);
                    }
                });
        BlockRenderLayerMap.INSTANCE.putFluids(RenderType.translucent(), still, flowing);
        for (Block block : BuiltInRegistries.BLOCK) {
            var id = BuiltInRegistries.BLOCK.getKey(block);
            if (!BlockRegistry.MOD_ID.equals(id.getNamespace())) {
                continue;
            }
            if (id.equals(BlockRegistry.id("pale_grass"))) {
                BlockRenderLayerMap.INSTANCE.putBlock(block, RenderType.translucent());
            } else if (block instanceof SurfaceMossBlock || block instanceof BetweenlandsLeavesBlock) {
                BlockRenderLayerMap.INSTANCE.putBlock(block, RenderType.cutoutMipped());
            } else if (block instanceof BetweenlandsPlantBlock || block instanceof BetweenlandsDoublePlantBlock
                    || block instanceof FallenLeavesBlock || block instanceof HollowLogBlock
                    || block instanceof HangingPlantBlock || block instanceof HazardousVineBlock
                    || block instanceof DoorBlock || block instanceof TrapDoorBlock || block instanceof LadderBlock) {
                BlockRenderLayerMap.INSTANCE.putBlock(block, RenderType.cutout());
            }
        }
    }
}
