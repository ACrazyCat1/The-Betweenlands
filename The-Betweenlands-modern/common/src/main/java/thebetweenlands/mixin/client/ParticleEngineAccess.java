package thebetweenlands.mixin.client;

import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.renderer.texture.TextureAtlas;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ParticleEngine.class)
public interface ParticleEngineAccess {
    @Accessor("textureAtlas")
    TextureAtlas thebetweenlands$getTextureAtlas();
}
