package thebetweenlands.client.render.entity;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.client.render.model.animation.MotionInput;
import thebetweenlands.common.entity.EntityBLLightningBolt;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.mixin.client.ParticleEngineAccess;

final class EntityParticles {
    // Four corners numbered 0..3 and a raised center at 4.
    private static final int[] SLUDGE_CORNERS = {1, 2, 3, 0, 4, 0};
    private static final int[] SPORE_CORNERS = {0, 1, 2, 3, 0, 4, 0};

    private EntityParticles() {}

    static void emit(String id, Entity entity) {
        ClientLevel level = (ClientLevel) entity.level();
        RandomSource random = level.random;
        switch (id) {
            case "sonic_scream" -> {
                float ticks = MotionInput.channels(entity).getFloat("ScreamTicks");
                double height = ticks < 25 ? 0.8 + ticks * 0.0125 : 1.25 - (25 - ticks) * 0.025;
                add(level, Kind.SONIC, entity.position().add(0, height, 0), entity.getLookAngle().scale(0.6));
            }
            case "lightning" -> ParticleLightningArc.warn((EntityBLLightningBolt) entity);
            case "lightning_strike" -> ParticleLightningArc.strike((EntityBLLightningBolt) entity);
            case "triggered_falling_block" -> {
                var pos = entity.blockPosition();
                if (random.nextInt(16) != 0 || !FallingBlock.isFree(level.getBlockState(pos.below()))) return;
                var state = level.getBlockState(pos);
                if (state.isAir()) return;
                boolean walkway = MotionInput.channels(entity).getBoolean("Walkway");
                level.addParticle(new BlockParticleOption(ParticleTypes.BLOCK, state), pos.getX() + random.nextFloat(),
                        pos.getY() + (walkway ? 1 : -0.05), pos.getZ() + random.nextFloat(),
                        walkway ? random.nextDouble() * 0.1 - 0.05 : 0,
                        walkway ? random.nextDouble() * 0.025 + 0.025 : 0,
                        walkway ? random.nextDouble() * 0.1 - 0.05 : 0);
            }
            case "gas_cloud" -> {
                Vec3 velocity = entity.getDeltaMovement();
                Vec3 center = entity.position().add(velocity).add(0, entity.getBbHeight() / 2, 0);
                add(level, Kind.GAS, center.add(jitter(random, 0.5)), velocity.add(jitter(random, 0.0625)));
            }
            case "sludge_wall_jet" -> {
                var item = BuiltInRegistries.ITEM.get(BlockRegistry.id("mud_brick_stairs_decay_3"));
                if (item.getDefaultInstance().isEmpty()) return;
                var debris = new ItemParticleOption(ParticleTypes.ITEM, item.getDefaultInstance());
                for (int i = 0; i < 8; i++) {
                    level.addParticle(debris, entity.getX(), entity.getY(), entity.getZ(),
                            (random.nextFloat() - 0.5) * 0.2, (random.nextFloat() - 0.5) * 0.125,
                            (random.nextFloat() - 0.5) * 0.2);
                }
            }
            case "snail_poison_jet" -> {
                for (int i = 0; i < 5; i++) {
                    var spell = Minecraft.getInstance().particleEngine.createParticle(ParticleTypes.EFFECT,
                            entity.getX(), entity.getY(0.5), entity.getZ(), 0, 0, 0);
                    if (spell != null) spell.setColor(1, 0, 0);
                }
            }
            case "urchin_spike_aoe" -> {
                if (entity.tickCount != 1) return;
                for (int i = 0; i < 64; i++) {
                    Vec3 velocity = jitter(random, 4).normalize().multiply(0.175, 0.15, 0.175).add(0, 0.35, 0);
                    add(level, Kind.SPIKE, entity.position().add(0, -0.25, 0), velocity);
                }
            }
            case "flame_jet", "spore_jet", "sludge_jet" -> {
                if (entity.tickCount == 1) jet(level, entity.position(), id);
            }
        }
    }

    private static Vec3 jitter(RandomSource random, double width) {
        return new Vec3(random.nextFloat() - 0.5, random.nextFloat() - 0.5, random.nextFloat() - 0.5).scale(width);
    }

    private static void jet(ClientLevel level, Vec3 origin, String id) {
        boolean sludge = id.equals("sludge_jet");
        boolean spore = id.equals("spore_jet");
        int count = sludge ? 6 : spore ? 7 : 5;
        for (int layer = 0; layer < (sludge ? 3 : 1); layer++) {
            double offset = spore ? 0.625 : layer * 0.125;
            for (int row = 0; row < (sludge ? 5 : 4); row++) {
                double y = offset + row * 0.5;
                for (int i = 0; i < count; i++) {
                    int corner = sludge ? SLUDGE_CORNERS[i] : spore ? SPORE_CORNERS[i] : i;
                    Vec3 pos = corner == 4 ? origin.add(0, y + 0.25, sludge ? offset : 0)
                            : origin.add((corner & 2) == 0 ? -0.075 : 0.075, y, (corner & 1) == 0 ? -0.075 : 0.075);
                    if (spore) {
                        add(level, Kind.SPORE, pos, jitter(level.random, 0.025));
                    } else if (sludge) {
                        add(level, Kind.DRIP, pos, new Vec3(10 * y * (level.random.nextFloat() - 0.5),
                                4 * y, 10 * y * (level.random.nextFloat() - 0.5)));
                    } else {
                        level.addParticle(ParticleTypes.FLAME, pos.x, pos.y, pos.z, 0, 0.01, 0);
                    }
                }
            }
        }
    }

    private enum Kind { SONIC, SPORE, GAS, SPIKE, DRIP }

    private static void add(ClientLevel level, Kind kind, Vec3 pos, Vec3 velocity) {
        Minecraft.getInstance().particleEngine.add(new Effect(level, kind, pos, velocity));
    }

    private static final class Effect extends TextureSheetParticle {
        private final Kind kind;
        private final float rotation;

        Effect(ClientLevel level, Kind kind, Vec3 pos, Vec3 velocity) {
            super(level, pos.x, pos.y, pos.z);
            this.kind = kind;
            setParticleSpeed(velocity.x, velocity.y, velocity.z);
            friction = 0.98F;
            rotation = random.nextBoolean() ? 0.015F : -0.015F;
            switch (kind) {
                case SONIC -> {
                    sprite(BlockRegistry.id("particle/sonic_scream"));
                    lifetime = 30;
                    friction = 1;
                    hasPhysics = false;
                    quadSize = 0;
                    setColor(1, 0.9F, 0.8F);
                }
                case GAS -> {
                    sprite(BlockRegistry.id("particle/gas_cloud"));
                    lifetime = 60;
                    quadSize = random.nextFloat() * 0.75F + 0.6F;
                    roll = oRoll = (random.nextFloat() * 2 - 1) * Mth.TWO_PI;
                    setColor(104F / 255, 196F / 255, 179F / 255);
                    alpha = 0;
                }
                case SPORE -> {
                    sprite(BlockRegistry.id("particle/particle_beam"));
                    lifetime = 50;
                    quadSize = 0.15F;
                    setColor(105F / 255, 70F / 255, 40F / 255);
                    alpha = 0;
                }
                case DRIP -> {
                    sprite(ResourceLocation.withDefaultNamespace("drip_hang"));
                    lifetime = 40 + random.nextInt(40);
                    quadSize = 0.25F;
                    setSize(0.01F, 0.01F);
                    setColor(0.4118F, 0.2745F, 0.1568F);
                }
                case SPIKE -> {
                    sprite(BlockRegistry.id("entity/urchin_spike"));
                    lifetime = 60;
                    gravity = 1;
                    quadSize = 0.1F;
                }
            }
        }

        private void sprite(ResourceLocation id) {
            var atlas = ((ParticleEngineAccess) Minecraft.getInstance().particleEngine).thebetweenlands$getTextureAtlas();
            setSprite(atlas.getSprite(id));
        }

        @Override
        public void tick() {
            if (kind == Kind.DRIP) {
                yd -= 0.01;
                if (age < 5) setParticleSpeed(xd * 0.02, yd * 0.02, zd * 0.02);
                if (age == 5) sprite(ResourceLocation.withDefaultNamespace("drip_fall"));
            }
            super.tick();
            oRoll = roll;
            switch (kind) {
                case SONIC -> {
                    quadSize = 2F * age / lifetime;
                    alpha = 1 - (float) age / lifetime;
                }
                case GAS -> {
                    roll += rotation;
                    alpha = 170F / 255 * Mth.clamp(Math.min(age, lifetime - age) / 15F, 0, 1);
                }
                case SPORE -> {
                    if (random.nextInt(6) == 0) age++;
                    roll += 0.5F;
                    quadSize = 0.15F * Math.max(0, 1 - (float) age / lifetime);
                    alpha = Mth.clamp(Math.min(age, lifetime - age) / 10F, 0, 1);
                }
                case SPIKE -> {
                    if (onGround) setParticleSpeed(xd * 0.01, yd * 0.01, zd * 0.01);
                    else roll = (float) Math.atan2(Math.sqrt(xd * xd + zd * zd), -yd) + Mth.PI;
                }
                case DRIP -> {
                    if (onGround || !level.getFluidState(net.minecraft.core.BlockPos.containing(x, y, z)).isEmpty()) remove();
                }
            }
        }

        @Override
        protected int getLightColor(float partialTick) {
            return kind == Kind.SPORE || kind == Kind.SONIC ? LightTexture.FULL_BRIGHT : super.getLightColor(partialTick);
        }

        @Override
        public ParticleRenderType getRenderType() {
            return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
        }
    }
}
