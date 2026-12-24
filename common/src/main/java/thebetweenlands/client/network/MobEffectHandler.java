package thebetweenlands.client.network;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.network.clientbound.MobEffectPayload;
import thebetweenlands.common.registries.SoundRegistry;
import thebetweenlands.common.registries.WorldgenRegistry;

public final class MobEffectHandler {
    private MobEffectHandler() {}

    public static void receive(MobEffectPayload payload) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null || !level.dimension().location().equals(payload.dimension())) return;
        switch (payload.effect()) {
            case DRUID_TELEPORT -> teleport(level, payload.position());
            case SNAIL_HATCH -> hatch(level, payload.position());
            case WIGHT_VOLATILE -> volatileSmoke(level, payload.position());
            case MUMMY_SUMMON -> summon(level, payload.position());
        }
    }

    private static void volatileSmoke(ClientLevel level, Vec3 pos) {
        var engine = Minecraft.getInstance().particleEngine;
        for (int i = 0; i < 80; i++) {
            Vec3 offset = new Vec3(level.random.nextFloat() * 0.7F, level.random.nextFloat() * 2.2F,
                    level.random.nextFloat() * 0.7F);
            Vec3 motion = offset.subtract(0.35F, 1.1F, 0.35F).normalize().scale(0.25);
            Vec3 point = pos.add(offset);
            var smoke = engine.createParticle(ParticleTypes.SMOKE, point.x, point.y, point.z, motion.x, motion.y, motion.z);
            if (smoke != null) smoke.setColor(45 / 255F, 66 / 255F, 49 / 255F);
        }
    }

    private static void teleport(ClientLevel level, Vec3 pos) {
        for (int degrees = 0; degrees < 360; degrees += 4) {
            float angle = (float) (degrees * Math.PI / 180);
            double dx = -Mth.sin(angle);
            double dz = Mth.cos(angle);
            for (int ring = 0; ring < 3; ring++) {
                level.addParticle(ParticleTypes.SMOKE, pos.x + dx * 0.25, pos.y + ring * 0.5, pos.z + dz * 0.25,
                        dx * 0.1, 0.01, dz * 0.1);
            }
        }
    }

    private static void hatch(ClientLevel level, Vec3 pos) {
        for (int i = 0; i < 51; i++) {
            level.addParticle(ParticleTypes.ITEM_SLIME, pos.x + (level.random.nextDouble() - 0.5) * 0.35F,
                    pos.y + level.random.nextDouble() * 0.175F, pos.z + (level.random.nextDouble() - 0.5) * 0.35F,
                    0, 0, 0);
        }
        level.playLocalSound(pos.x, pos.y, pos.z, SoundRegistry.SQUISH, SoundSource.NEUTRAL, 1, 0.8F, false);
    }

    private static void summon(ClientLevel level, Vec3 pos) {
        var mud = new BlockParticleOption(ParticleTypes.BLOCK, WorldgenRegistry.block("mud").defaultBlockState());
        Vec3 center = pos.add(0.35F, 1.1F, 0.35F);
        for (int i = 0; i < 250; i++) {
            Vec3 point = pos.add(-0.75 + level.random.nextFloat() * 1.5F, -2 + level.random.nextFloat() * 4F,
                    -0.75 + level.random.nextFloat() * 1.5F);
            Vec3 velocity = point.subtract(center).normalize().scale(0.25);
            level.addParticle(mud, point.x, point.y, point.z, velocity.x, velocity.y, velocity.z);
        }
    }
}
