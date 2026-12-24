package thebetweenlands.client.render.fog;

import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.client.render.sky.BetweenlandsSkyEffects;
import thebetweenlands.common.fluid.BetweenlandsLiquid;

import static thebetweenlands.common.world.gen.biome.decorator.DecoratorPositionProvider.CAVE_START;
import static thebetweenlands.common.world.gen.biome.decorator.DecoratorPositionProvider.CAVE_WATER_HEIGHT;

public final class SwampWaterFog {
    private static float shaderDensity;

    private SwampWaterFog() {
    }

    public static boolean isSubmerged(Camera camera, ClientLevel level) {
        if (level == null || camera.getFluidInCamera() != FogType.WATER) {
            return false;
        }
        return BetweenlandsLiquid.SWAMP_WATER.source().isSame(level.getFluidState(camera.getBlockPosition()).getType());
    }

    public static Vec3 color(ClientLevel level, BlockPos pos) {
        int red = 0;
        int green = 0;
        int blue = 0;
        for (int x = -1; x <= 1; x++) {
            for (int z = -1; z <= 1; z++) {
                int rgb = level.getBiome(pos.offset(x, 0, z)).value().getWaterColor();
                red += rgb >> 16 & 255;
                green += rgb >> 8 & 255;
                blue += rgb & 255;
            }
        }
        float surface = Mth.clamp((pos.getY() - CAVE_WATER_HEIGHT) / (float) (CAVE_START - CAVE_WATER_HEIGHT), 0.0F, 1.0F);
        float scale = level.dimension().location().equals(BetweenlandsSkyEffects.ID) ? 0.5F : 1.0F;
        return new Vec3(channel(red, 19, surface, scale), channel(green, 24, surface, scale),
                channel(blue, 68, surface, scale));
    }

    private static float channel(int total, int deep, float surface, float scale) {
        int tint = (int) ((total / 9) * surface + deep * (1.0F - surface) + 0.5F);
        return tint / 255.0F * scale;
    }

    public static float density(Camera camera) {
        return camera.getEntity() instanceof LivingEntity living && living.hasEffect(MobEffects.WATER_BREATHING)
                ? 0.1F : 0.4F;
    }

    public static void setShaderDensity(float density) {
        shaderDensity = density;
    }

    public static float getShaderDensity() {
        return shaderDensity;
    }
}
