package thebetweenlands.fabric;

import net.minecraft.client.gui.screens.MenuScreens;
import thebetweenlands.common.registries.MenuRegistry;
import thebetweenlands.common.inventory.container.StationMenu;
import thebetweenlands.client.gui.inventory.StationScreens;
import thebetweenlands.client.gui.inventory.ItemInventoryScreens;
import thebetweenlands.client.gui.inventory.GuiSilkBundle;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import thebetweenlands.client.audio.ambience.AmbienceEnvironment;
import thebetweenlands.client.network.MobEffectHandler;
import thebetweenlands.client.network.RecruitmentKeys;
import thebetweenlands.common.network.clientbound.MobEffectPayload;
import thebetweenlands.common.network.serverbound.PlayerActionPayload;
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
        for (var station : StationMenu.values()) {
            MenuScreens.register(station.type(), StationScreens::create);
        }
        for (var menu : MenuRegistry.values()) {
            if (menu.armor) MenuScreens.register(menu.type(), ItemInventoryScreens::armor);
            else MenuScreens.register(menu.type(), GuiSilkBundle::new);
        }
        PlayerActionPayload.registerSender(ClientPlayNetworking::send);
        KeyBindingHelper.registerKeyBinding(RecruitmentKeys.USE_RING);
        KeyBindingHelper.registerKeyBinding(RecruitmentKeys.SECONDARY);
        KeyBindingHelper.registerKeyBinding(RecruitmentKeys.MENU);
        ClientPlayNetworking.registerGlobalReceiver(AmbienceSnapshot.TYPE,
                (payload, context) -> AmbienceEnvironment.receive(payload));
        ClientPlayNetworking.registerGlobalReceiver(MobEffectPayload.TYPE,
                (payload, context) -> MobEffectHandler.receive(payload));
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
            switch (id.getPath()) {
                case "black_ice", "silt_glass", "silt_glass_pane", "filtered_silt_glass",
                        "filtered_silt_glass_stained", "filtered_silt_glass_pane", "dentrothyst",
                        "polished_dentrothyst", "polished_dentrothyst_pane", "mist_bridge", "puddle", "tree_portal" -> {
                    BlockRenderLayerMap.INSTANCE.putBlock(block, RenderType.translucent());
                    continue;
                }
                case "algae", "root_pod", "sapling_spirit_tree", "aspectrus_crop", "fungus_crop", "middle_fruit_bush",
                        "lattice", "lattice_fine", "amate_paper_pane_1", "amate_paper_pane_2", "amate_paper_pane_3",
                        "sulfur_torch", "damp_torch", "sulfur_torch_extinguished", "lantern_paper_1", "lantern_paper_2",
                        "lantern_paper_3", "lantern_silt_glass", "bauble", "dungeon_wall_candle", "mud_brick_alcove",
                        "alembic", "animator", "censer", "compost_bin", "crab_pot", "crab_pot_filter", "fish_trimming_table",
                        "fishing_tackle_box", "infuser", "mortar", "moth_house", "purifier", "repeller", "smoking_rack",
                        "wind_chime", "weedwood_barrel", "syrmorite_barrel", "weedwood_rubber_tap", "syrmorite_rubber_tap",
                        "silt_glass_jar", "filtered_silt_glass_jar", "present", "water_filter", "steeping_pot", "moss_bed",
                        "walkway", "wooden_support_beam_rotten_1", "wooden_support_beam_rotten_2",
                        "wooden_support_beam_rotten_3" -> {
                    BlockRenderLayerMap.INSTANCE.putBlock(block, RenderType.cutout());
                    continue;
                }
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
