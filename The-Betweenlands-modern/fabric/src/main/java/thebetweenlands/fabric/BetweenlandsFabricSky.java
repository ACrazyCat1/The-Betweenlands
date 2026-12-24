package thebetweenlands.fabric;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientWorldEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.CoreShaderRegistrationCallback;
import net.fabricmc.fabric.api.client.rendering.v1.DimensionRenderingRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import thebetweenlands.client.render.sky.BetweenlandsSkyEffects;
import thebetweenlands.client.render.sky.BetweenlandsSkyRenderer;
import thebetweenlands.client.gui.menu.GuiMainMenuBackground;
import thebetweenlands.client.render.sky.BloodSkyRenderer;

public final class BetweenlandsFabricSky implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ResourceKey<Level> dimension = ResourceKey.create(Registries.DIMENSION, BetweenlandsSkyEffects.ID);
        DimensionRenderingRegistry.registerDimensionEffects(BetweenlandsSkyEffects.ID, new BetweenlandsSkyEffects());
        DimensionRenderingRegistry.registerSkyRenderer(dimension, context -> BetweenlandsSkyRenderer.render(
                context.world(), context.camera(), context.tickCounter().getGameTimeDeltaPartialTick(false),
                context.positionMatrix(), context.projectionMatrix(),
                Minecraft.getInstance().gui.getBossOverlay().shouldCreateWorldFog()));
        CoreShaderRegistrationCallback.EVENT.register(context -> context.register(BetweenlandsSkyRenderer.SKY_FOG_SHADER,
                DefaultVertexFormat.POSITION_TEX, BetweenlandsSkyRenderer::setSkyFogShader));
        CoreShaderRegistrationCallback.EVENT.register(context -> context.register(BetweenlandsSkyRenderer.AURORA_SHADER,
                DefaultVertexFormat.POSITION_TEX_COLOR, BetweenlandsSkyRenderer::setAuroraShader));
        CoreShaderRegistrationCallback.EVENT.register(context -> context.register(BloodSkyRenderer.SHADER,
                DefaultVertexFormat.POSITION_TEX, BloodSkyRenderer::setShader));
        CoreShaderRegistrationCallback.EVENT.register(context -> context.register(GuiMainMenuBackground.SHADER,
                DefaultVertexFormat.POSITION_TEX, GuiMainMenuBackground::setShader));
        ClientWorldEvents.AFTER_CLIENT_WORLD_CHANGE.register((client, world) -> BetweenlandsSkyRenderer.releaseBuffers());
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> BetweenlandsSkyRenderer.releaseBuffers());
    }
}
