package thebetweenlands.neoforge;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.ShaderInstance;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.client.event.RegisterDimensionSpecialEffectsEvent;
import net.neoforged.neoforge.client.event.RegisterShadersEvent;
import net.neoforged.neoforge.event.level.LevelEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import org.joml.Matrix4f;
import thebetweenlands.client.render.sky.BetweenlandsSkyEffects;
import thebetweenlands.client.render.sky.BetweenlandsSkyRenderer;
import thebetweenlands.client.gui.menu.GuiMainMenuBackground;
import thebetweenlands.client.render.sky.BloodSkyRenderer;
import thebetweenlands.common.registries.BlockRegistry;

import java.io.IOException;

@EventBusSubscriber(modid = BlockRegistry.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class BetweenlandsNeoForgeSky extends BetweenlandsSkyEffects {
    @SubscribeEvent
    public static void register(RegisterDimensionSpecialEffectsEvent event) {
        event.register(ID, new BetweenlandsNeoForgeSky());
    }

    @SubscribeEvent
    public static void registerShaders(RegisterShadersEvent event) throws IOException {
        event.registerShader(new ShaderInstance(event.getResourceProvider(), BetweenlandsSkyRenderer.SKY_FOG_SHADER,
                DefaultVertexFormat.POSITION_TEX), BetweenlandsSkyRenderer::setSkyFogShader);
        event.registerShader(new ShaderInstance(event.getResourceProvider(), BetweenlandsSkyRenderer.AURORA_SHADER,
                DefaultVertexFormat.POSITION_TEX_COLOR), BetweenlandsSkyRenderer::setAuroraShader);
        event.registerShader(new ShaderInstance(event.getResourceProvider(), BloodSkyRenderer.SHADER,
                DefaultVertexFormat.POSITION_TEX), BloodSkyRenderer::setShader);
        event.registerShader(new ShaderInstance(event.getResourceProvider(), GuiMainMenuBackground.SHADER,
                DefaultVertexFormat.POSITION_TEX), GuiMainMenuBackground::setShader);
    }

    @Override
    public boolean renderSky(ClientLevel level, int ticks, float partialTick,
                             Matrix4f positionMatrix, Camera camera, Matrix4f projectionMatrix,
                             boolean foggy,
                             Runnable setupFog) {
        setupFog.run();
        BetweenlandsSkyRenderer.render(level, camera, partialTick, positionMatrix, projectionMatrix, foggy);
        return true;
    }

    @EventBusSubscriber(modid = BlockRegistry.MOD_ID, value = Dist.CLIENT)
    public static final class LevelEvents {
        @SubscribeEvent
        public static void unload(LevelEvent.Unload event) {
            if (event.getLevel() instanceof ClientLevel level && level.effects() instanceof BetweenlandsSkyEffects) {
                BetweenlandsSkyRenderer.releaseBuffers();
            }
        }
    }
}
