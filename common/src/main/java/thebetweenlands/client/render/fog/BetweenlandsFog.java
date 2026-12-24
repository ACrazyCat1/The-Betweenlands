package thebetweenlands.client.render.fog;

import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.client.audio.ambience.AmbienceEnvironment;
import thebetweenlands.client.render.sky.BetweenlandsSkyEffects;
import thebetweenlands.client.render.sky.BloodSkyRenderer;
import thebetweenlands.common.world.event.EventBloodSky;
import thebetweenlands.common.world.event.EventSpoopy;

import static thebetweenlands.common.world.gen.biome.decorator.DecoratorPositionProvider.CAVE_START;
import static thebetweenlands.common.world.gen.biome.decorator.DecoratorPositionProvider.PITSTONE_HEIGHT;

public final class BetweenlandsFog {
    private static final float COLOR_INCREMENT = 0.001F;
    private static final MarshFog MARSH_0 = new MarshFog();
    private static final MarshFog MARSH_1 = new MarshFog();
    private static final FogGenerator DENSE_FOG = new FogGenerator(0L);
    private static ClientLevel level;
    private static float fade = 1.0F;
    private static float lastFade = 1.0F;
    private static Fog previous;
    private static Fog current;
    private static boolean linearShaderActive;

    private BetweenlandsFog() {
    }

    public static void tickFade() {
        lastFade = fade;
        fade = Mth.approach(fade, AmbienceEnvironment.isActive(level, AmbienceEnvironment.DENSE_FOG)
                ? 0.0F : 1.0F, 0.002F);
    }

    public static float getFade(float partialTick) {
        return fade + (fade - lastFade) * partialTick;
    }

    public static void tick(Minecraft client) {
        if (client.level != level) {
            previous = current = null;
            fade = lastFade = 1.0F;
            level = client.level;
        }
        if (level == null || !level.dimension().location().equals(BetweenlandsSkyEffects.ID) || client.player == null) {
            return;
        }

        // The legacy fog state uses the player's eyes, even in third person.
        Vec3 eyes = client.player.getEyePosition();
        float distance = client.options.getEffectiveRenderDistance() * 16.0F;
        var biome = level.getBiome(BlockPos.containing(eyes));
        ResourceLocation biomeId = biome.unwrapKey().map(key -> key.location()).orElse(null);
        boolean betweenlandsBiome = biomeId != null && biomeId.getNamespace().equals(BetweenlandsSkyEffects.ID.getNamespace());
        MarshFog marsh = marshFog(biomeId);
        int rgb = biome.value().getFogColor();
        float start = betweenlandsBiome ? distance * 0.5F : distance;
        float end = distance;
        if (marsh != null) {
            start = Math.min(10.0F, start);
            if (client.getCameraEntity() != null && client.getCameraEntity().getY() > CAVE_START) {
                float span = distance - start;
                end = start + (span * marsh.range.end() + 16.0F);
                start += span * marsh.range.start();
                float brightness = Mth.clamp(110.0F - marsh.range.end() * 110.0F, 0.0F, 110.0F);
                rgb = brighten(rgb >> 16 & 255, brightness) << 16
                        | brighten(rgb >> 8 & 255, brightness) << 8
                        | brighten(rgb & 255, brightness);
            }
        }
        Fog biomeFog = new Fog(start, end,
                betweenlandsBiome ? (rgb >> 16 & 255) / 255.0F : 0.5F,
                betweenlandsBiome ? (rgb >> 8 & 255) / 255.0F : 0.5F,
                betweenlandsBiome ? (rgb & 255) / 255.0F : 0.5F);
        float multiplier = caveMultiplier(eyes.y, end);
        boolean cave = eyes.y < CAVE_START;
        Fog target = cave
                ? new Fog(Math.min(144.0F, start) * multiplier, Math.min(192.0F, end) * multiplier,
                        biomeFog.red * multiplier, biomeFog.green * multiplier, biomeFog.blue * multiplier)
                : biomeFog;

        if (current == null) {
            // Legacy initialization starts at the ambient range and the unscaled biome RGB.
            current = new Fog(target.start, target.end, biomeFog.red, biomeFog.green, biomeFog.blue);
        }
        float colorRate = COLOR_INCREMENT;
        boolean bloodSky = AmbienceEnvironment.isActive(level, EventBloodSky.ID);
        boolean spoopy = AmbienceEnvironment.isActive(level, EventSpoopy.ID);
        boolean winter = AmbienceEnvironment.isActive(level, AmbienceEnvironment.WINTER);
        if ((bloodSky || spoopy) && !winter && !BloodSkyRenderer.available()) {
            target = new Fog(target.start, target.end, bloodSky ? 0.74F : 0.4F, bloodSky ? 0.18F : 0.22F, 0.08F);
        }
        if (winter) {
            // Winter's low-priority handler starts from ambient fog, superseding Dense Fog.
            float blend = Mth.clamp((float) (client.player.getY() - CAVE_START + 10) / 10, 0, 1);
            float snow = AmbienceEnvironment.snowfall(level);
            float winterStart = Math.min(2 + distance * 0.8F / (1 + snow), target.start);
            float winterEnd = Math.min(8 + distance / (1 + snow * 0.5F), target.end);
            float brightness = Mth.clamp(0.2F * snow, 0.5F, 0.8F);
            target = new Fog(Mth.lerp(blend, target.start, winterStart), Mth.lerp(blend, target.end, winterEnd),
                    Mth.lerp(blend, target.red, brightness), Mth.lerp(blend, target.green, brightness),
                    Mth.lerp(blend, target.blue, brightness));
            colorRate = Math.max(colorRate, 0.008F);
        } else if (client.player.getY() > CAVE_START && AmbienceEnvironment.isActive(level, AmbienceEnvironment.DENSE_FOG)) {
            var range = DENSE_FOG.sample(client.player.getX(), client.player.getZ(), 0.2F, 1.0F);
            float reduction = end > 64.0F ? 1.0F : (64.0F - end) / 64.0F;
            float denseStart = Math.min(144.0F, start) / Math.max(8.0F * reduction, 1.0F) * range.start();
            float denseEnd = Math.min(192.0F, end) / Math.max(3.0F * reduction, 1.0F) * range.end();
            float light = (bloodSky || spoopy) && BloodSkyRenderer.available() ? 0 : 80.0F / 255.0F;
            target = new Fog(Math.min(target.start, denseStart), Math.min(target.end, denseEnd),
                    Mth.lerp(light, target.red, 1.0F), Mth.lerp(light, target.green, 1.0F),
                    Mth.lerp(light, target.blue, 1.0F));
        }
        previous = current;
        float distanceRate = cave ? 2.0F : 1.0F;
        current = new Fog(
                approachDistance(current.start, target.start, distance, distanceRate),
                approachDistance(current.end, target.end, distance, distanceRate),
                Mth.approach(current.red, target.red, colorRate),
                Mth.approach(current.green, target.green, colorRate),
                Mth.approach(current.blue, target.blue, colorRate));
        // Legacy updates the Marsh instance at the player's feet after calculating the target at eye height.
        MarshFog feetMarsh = marshFog(level.getBiome(client.player.blockPosition())
                .unwrapKey().map(key -> key.location()).orElse(null));
        if (feetMarsh != null) {
            feetMarsh.range = feetMarsh.generator.sample(client.player.getX(), client.player.getZ(), 0.0F, 1.0F);
        }
    }

    private static MarshFog marshFog(ResourceLocation biome) {
        if (biome == null || !biome.getNamespace().equals(BetweenlandsSkyEffects.ID.getNamespace())) {
            return null;
        }
        return switch (biome.getPath()) {
            case "marsh_0" -> MARSH_0;
            case "marsh_1" -> MARSH_1;
            default -> null;
        };
    }

    private static int brighten(int channel, float brightness) {
        return (int) (channel + (255 - channel) / 255.0D * brightness);
    }

    public static Fog sample(Camera camera, float partialTick) {
        if (current == null || level != Minecraft.getInstance().level || camera.getFluidInCamera() != FogType.NONE
                || camera.getEntity() instanceof LivingEntity living
                && (living.hasEffect(MobEffects.BLINDNESS) || living.hasEffect(MobEffects.DARKNESS))) {
            return null;
        }
        return new Fog(
                Mth.lerp(partialTick, previous.start, current.start),
                Mth.lerp(partialTick, previous.end, current.end),
                Mth.lerp(partialTick, previous.red, current.red),
                Mth.lerp(partialTick, previous.green, current.green),
                Mth.lerp(partialTick, previous.blue, current.blue));
    }

    public static void setLinearShaderActive(boolean active) {
        linearShaderActive = active;
    }

    public static boolean isLinearShaderActive() {
        return linearShaderActive;
    }

    private static float caveMultiplier(double y, float distance) {
        if (y >= CAVE_START) {
            return 1.0F;
        }
        float depth = 1.0F - (float) (CAVE_START - y) / CAVE_START;
        depth = Math.max(depth, 0.0F);
        float multiplier = depth;
        multiplier *= Math.pow(depth, 8.5D);
        multiplier = multiplier * 0.95F + 0.05F;
        if (y <= PITSTONE_HEIGHT && multiplier < 0.3F) {
            multiplier += Math.pow((0.3F - multiplier) / PITSTONE_HEIGHT * (PITSTONE_HEIGHT - y), 0.85D);
        }
        multiplier = Mth.clamp(multiplier, 0.1F, 1.0F);
        float reduction = distance > 128.0F ? 0.0F : 1.0F - distance / 128.0F;
        return multiplier + (1.0F - multiplier) * (float) Math.pow(reduction, 2.25D);
    }

    private static float approachDistance(float current, float target, float distance, float rate) {
        float step = Math.abs(current - target) / distance / 2.0F * rate;
        return Mth.approach(current, target, step);
    }

    private static final class MarshFog {
        // The 1.12.2 client constructs its world with seed zero on join and dimension change.
        private final FogGenerator generator = new FogGenerator(0L);
        private FogGenerator.Range range = new FogGenerator.Range(0.0F, 0.0F);
    }

    public record Fog(float start, float end, float red, float green, float blue) {
    }
}
