package thebetweenlands.client;

import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.block.plant.ConnectedBushBlock;
import thebetweenlands.common.block.plant.HarvestDoublePlantBlock;
import thebetweenlands.common.block.terrain.BetweenlandsLeavesBlock;
import thebetweenlands.common.block.terrain.SpiritTreeLeavesBlock;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.mixin.client.ParticleEngineAccess;

public final class PlantParticles {
    private static final ResourceLocation SUNDEW = BlockRegistry.id("sundew");
    private static final ResourceLocation BUSH = BlockRegistry.id("weedwood_bush");
    private static final SoundEvent RUSTLE = SoundEvent.createVariableRangeEvent(BlockRegistry.id("gecko_hide"));
    private static final Map<Entity, Float> NEXT_RUSTLE = new WeakHashMap<>();

    private PlantParticles() {}

    public static void animate(ClientLevel level, BlockPos pos, BlockState state, RandomSource random) {
        if (state.getBlock() instanceof SpiritTreeLeavesBlock) {
            if (random.nextInt(100) == 0) {
                add(new Insect(level, pos.getX() + random.nextDouble() * 0.5,
                        pos.getY() + random.nextDouble() * 0.5, pos.getZ() + random.nextDouble() * 0.5, true));
            }
        } else if (state.getBlock() instanceof BetweenlandsLeavesBlock && level.random.nextInt(160) == 0) {
            if (level.isEmptyBlock(pos.below())) {
                add(new Leaf(level, pos.getX() + random.nextFloat(), pos.getY(), pos.getZ() + random.nextFloat(),
                        Vec3.ZERO, 1.0F + random.nextFloat() * 1.25F));
            }
        } else if (state.getBlock() instanceof HarvestDoublePlantBlock
                && BuiltInRegistries.BLOCK.getKey(state.getBlock()).equals(SUNDEW) && level.random.nextInt(35) == 0) {
            add(new Insect(level, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, false));
        }
    }

    public static void rustle(ClientLevel level, Entity entity, BlockState state) {
        if (!(state.getBlock() instanceof ConnectedBushBlock)
                || !BuiltInRegistries.BLOCK.getKey(state.getBlock()).equals(BUSH)) {
            return;
        }
        float previous = NEXT_RUSTLE.getOrDefault(entity, 0.0F);
        if (entity.walkDist <= previous) {
            return;
        }
        NEXT_RUSTLE.put(entity, entity.walkDist + 0.8F);
        float strength = Math.min((entity.walkDist - previous) * 40, 1);
        var bounds = entity.getBoundingBox();
        BlockPos start = BlockPos.containing(bounds.minX, bounds.minY, bounds.minZ);
        BlockPos end = BlockPos.containing(bounds.maxX, bounds.maxY, bounds.maxZ);
        for (BlockPos pos : BlockPos.betweenClosed(start, end)) {
            if (level.getBlockState(pos).is(state.getBlock())) {
                spawnBushLeaves(level, pos, (int) (60 * strength) + 1);
            }
        }
        level.playLocalSound(entity, RUSTLE, SoundSource.BLOCKS, 0.4F, level.random.nextFloat() * 0.3F + 0.7F);
    }

    public static void spawnBushLeaves(ClientLevel level, BlockPos pos, int count) {
        for (int i = 0; i < count; i++) {
            var random = level.random;
            float x = random.nextFloat() * 2 - 1;
            float y = random.nextFloat() * 2 - 0.5F;
            float z = random.nextFloat() * 2 - 1;
            Vec3 velocity = new Vec3(x, y, z).scale(0.01F + random.nextFloat() * 0.07F);
            add(new Leaf(level, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, velocity, 1));
        }
    }

    private static void add(TextureSheetParticle particle) {
        Minecraft.getInstance().particleEngine.add(particle);
    }

    private static TextureAtlasSprite[] frames(String name, int count) {
        var atlas = ((ParticleEngineAccess) Minecraft.getInstance().particleEngine).thebetweenlands$getTextureAtlas();
        TextureAtlasSprite[] frames = new TextureAtlasSprite[count];
        for (int i = 0; i < count; i++) {
            frames[i] = atlas.getSprite(BlockRegistry.id("plant/" + name + "/" + i));
        }
        return frames;
    }

    private abstract static class Animated extends TextureSheetParticle {
        private final TextureAtlasSprite[] frames;
        private final int frameTime;
        private int animationTick;

        private Animated(ClientLevel level, double x, double y, double z, String name, int count, int frameTime) {
            super(level, x, y, z);
            frames = frames(name, count);
            this.frameTime = frameTime;
            animationTick = random.nextInt(count) * frameTime;
            setSprite(frames[animationTick / frameTime]);
            lifetime = 400;
        }

        void animate() {
            ++animationTick;
            setSprite(frames[animationTick / frameTime % frames.length]);
        }

        @Override
        public ParticleRenderType getRenderType() {
            return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
        }
    }

    private static final class Insect extends Animated {
        private final boolean butterfly;
        private final float speed;
        private final float jitter;
        private Vec3 target;

        private Insect(ClientLevel level, double x, double y, double z, boolean butterfly) {
            super(level, x, y, z, butterfly ? "spirit_butterfly" : "fly", 2, butterfly ? 3 : 1);
            this.butterfly = butterfly;
            speed = butterfly ? 0.025F : 0.05F;
            jitter = butterfly ? 0.01F : 0.025F;
            quadSize *= 0.1F + (butterfly ? 0.4F : 0.25F) * level.random.nextFloat();
            target = new Vec3(x, y, z);
        }

        @Override
        public void tick() {
            animate();
            super.tick();
            RandomSource random = level.random;
            move(random.nextFloat() * jitter * 2 - jitter, random.nextFloat() * jitter * 2 - jitter,
                    random.nextFloat() * jitter * 2 - jitter);
            Vec3 position = new Vec3(x, y, z);
            Vec3 delta = target.subtract(position);
            if (inSwampWater(position)) {
                yd += removed ? 0.33 : 0.08;
                target = position;
            } else if (delta.length() <= speed + jitter) {
                target = position.add(random.nextFloat() * 2 - 1, random.nextFloat() * 2 - 1, random.nextFloat() * 2 - 1);
                if (inSwampWater(target.add(0, 0.5, 0))) {
                    target = position;
                }
            } else {
                Vec3 motion = delta.normalize().scale(speed);
                move(motion.x, motion.y, motion.z);
            }
        }

        private boolean inSwampWater(Vec3 pos) {
            var block = level.getBlockState(BlockPos.containing(pos)).getBlock();
            return BuiltInRegistries.BLOCK.getKey(block).equals(BlockRegistry.id("swamp_water"));
        }

        @Override
        protected int getLightColor(float partialTick) {
            return butterfly ? LightTexture.FULL_BRIGHT : super.getLightColor(partialTick);
        }
    }

    private static final class Leaf extends Animated {
        private Leaf(ClientLevel level, double x, double y, double z, Vec3 velocity, float scale) {
            super(level, x, y, z, "leaf", 5, 6);
            setParticleSpeed(velocity.x, velocity.y, velocity.z);
            quadSize *= scale;
        }

        @Override
        public void tick() {
            xo = x;
            yo = y;
            zo = z;
            yd -= 0.04 * 0.16F;
            move(xd, yd, zd);
            xd *= 0.9800000190734863;
            yd *= 0.9800000190734863;
            zd *= 0.9800000190734863;
            if (lifetime-- <= 40) {
                setAlpha(lifetime / 40.0F);
                if (lifetime-- <= 0) {
                    remove();
                }
            }
            if (yo == y) {
                remove();
            } else {
                animate();
            }
        }
    }
}
