package thebetweenlands.fabric;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import thebetweenlands.client.audio.ambience.AmbienceEnvironment;
import thebetweenlands.common.world.storage.location.AmbienceSnapshot;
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
import thebetweenlands.common.block.plant.ConnectedBushBlock;
import thebetweenlands.common.block.plant.EdgePlantBlock;
import thebetweenlands.common.block.terrain.SpiritTreeLeavesBlock;
import thebetweenlands.common.block.plant.BlockUnderwaterDecoration;
import thebetweenlands.common.block.WaterloggableAttachmentBlock;
import thebetweenlands.common.block.terrain.BetweenstonePebblePileBlock;
import thebetweenlands.common.block.plant.BetweenlandsPlantBlock;
import thebetweenlands.common.block.plant.FallenLeavesBlock;
import thebetweenlands.common.block.plant.HangingPlantBlock;
import thebetweenlands.common.block.plant.HazardousVineBlock;
import thebetweenlands.common.block.plant.HollowLogBlock;
import thebetweenlands.common.block.plant.SurfaceMossBlock;
import thebetweenlands.common.block.plant.SwampReedBlock;
import thebetweenlands.common.block.terrain.BetweenlandsLeavesBlock;
import thebetweenlands.common.fluid.BetweenlandsLiquid;
import thebetweenlands.common.registries.BlockRegistry;

public final class BetweenlandsFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(AmbienceSnapshot.TYPE,
                (payload, context) -> AmbienceEnvironment.receive(payload));
        EdgePlantRenderLayer.register();
        for (var liquid : BetweenlandsLiquid.values()) {
            var handler = new SimpleFluidRenderHandler(liquid.stillTexture(), liquid.flowingTexture()) {
                @Override
                public int getFluidColor(BlockAndTintGetter world, BlockPos pos, FluidState state) {
                    return liquid == BetweenlandsLiquid.SWAMP_WATER ? SwampWaterColors.tint(world, pos) : 0xFFFFFF;
                }
            };
            FluidRenderHandlerRegistry.INSTANCE.register(liquid.source(), liquid.flowing(), handler);
            BlockRenderLayerMap.INSTANCE.putFluids(RenderType.translucent(), liquid.source(), liquid.flowing());
        }
        for (Block block : BuiltInRegistries.BLOCK) {
            var id = BuiltInRegistries.BLOCK.getKey(block);
            if (!BlockRegistry.MOD_ID.equals(id.getNamespace())) {
                continue;
            }
            if (id.equals(BlockRegistry.id("swamp_grass"))) {
                BlockRenderLayerMap.INSTANCE.putBlock(block, RenderType.cutoutMipped());
                continue;
            }
            if (id.equals(BlockRegistry.id("pale_grass")) || id.equals(BlockRegistry.id("bulb_capped_mushroom"))) {
                BlockRenderLayerMap.INSTANCE.putBlock(block, RenderType.translucent());
            } else if (block instanceof SpiritTreeLeavesBlock) {
                BlockRenderLayerMap.INSTANCE.putBlock(block, RenderType.cutout());
            } else if (block instanceof SurfaceMossBlock || block instanceof BetweenlandsLeavesBlock || block instanceof ConnectedBushBlock) {
                BlockRenderLayerMap.INSTANCE.putBlock(block, RenderType.cutoutMipped());
            } else if (!(block instanceof EdgePlantBlock) && block instanceof BetweenlandsPlantBlock || block instanceof BetweenlandsDoublePlantBlock
                    || block instanceof FallenLeavesBlock || block instanceof HollowLogBlock
                    || block instanceof HangingPlantBlock || block instanceof HazardousVineBlock || block instanceof SwampReedBlock
                    || block instanceof BlockUnderwaterDecoration || block instanceof WaterloggableAttachmentBlock
                    || block instanceof BetweenstonePebblePileBlock
                    || block instanceof DoorBlock || block instanceof TrapDoorBlock || block instanceof LadderBlock) {
                BlockRenderLayerMap.INSTANCE.putBlock(block, RenderType.cutout());
            }
        }
    }
}
