package thebetweenlands.common.world.event;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;
import thebetweenlands.common.entity.EntityBLLightningBolt;
import thebetweenlands.common.registries.BlockRegistry;

public final class EventThunderstorm extends TimedEnvironmentEvent {
    public static final ResourceLocation ID = BlockRegistry.id("thunderstorm");
    private final EventHeavyRain heavyRain;
    private int updateLCG = RandomSource.create().nextInt();

    EventThunderstorm(EventHeavyRain heavyRain) {
        this.heavyRain = heavyRain;
    }

    @Override
    protected int getOffTime(RandomSource random) {
        return 5000 + random.nextInt(4000);
    }

    @Override
    protected int getOnTime(RandomSource random) {
        return 4000 + random.nextInt(4000);
    }

    @Override
    protected boolean canActivate() {
        return heavyRain.isActive();
    }

    @Override
    public void tick(RandomSource random) {
        if (isActive() || heavyRain.isActive()) {
            super.tick(random);
        }
        if (isActive() && !heavyRain.isActive()) {
            resetInactive(random);
        }
    }

    void tickChunk(ServerLevel level, LevelChunk chunk) {
        if (!isActive() || level.random.nextInt(2500) != 0) return;

        updateLCG = updateLCG * 3 + 1013904223;
        int bits = updateLCG >> 2;
        BlockPos seed = chunk.getPos().getBlockAt(bits & 15, 0, bits >> 8 & 15);
        // Attraction simulacrums take priority once their active effects are available.
        BlockPos flying = nearbyFlyingPlayer(level, seed);
        BlockPos target = flying != null ? flying : nearbyEntityOrSurface(level, seed);
        if ((target.getY() > 150 || level.random.nextInt(8) == 0) && level.isRainingAt(target)) {
            EntityBLLightningBolt.spawn(level, target, flying != null);
        }
    }

    private static BlockPos nearbyFlyingPlayer(ServerLevel level, BlockPos seed) {
        ServerPlayer closest = null;
        double best = 50 * 50;
        for (var player : level.players()) {
            if (player.getY() <= 130 || (player.onGround() && !player.isPassenger())) continue;
            double dx = seed.getX() - player.getX();
            double dz = seed.getZ() - player.getZ();
            double distance = dx * dx + dz * dz;
            if (distance < best && player.getY() - level.getHeight(Heightmap.Types.WORLD_SURFACE,
                    player.getBlockX(), player.getBlockZ()) > 8) {
                best = distance;
                closest = player;
            }
        }
        if (closest == null) return null;

        var motion = (closest.isPassenger() ? closest.getVehicle() : closest).getDeltaMovement();
        var pos = closest.blockPosition();
        return BlockPos.containing(pos.getX() + motion.x * 60 + level.random.nextInt(5) - 2,
                pos.getY() + motion.y * 60 + level.random.nextInt(5) - 2,
                pos.getZ() + motion.z * 60 + level.random.nextInt(5) - 2);
    }

    private static BlockPos nearbyEntityOrSurface(ServerLevel level, BlockPos seed) {
        var surface = level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING, seed);
        var bounds = new AABB(surface.getX(), surface.getY(), surface.getZ(),
                surface.getX(), level.getMaxBuildHeight(), surface.getZ()).inflate(3);
        var targets = level.getEntitiesOfClass(LivingEntity.class, bounds,
                entity -> entity.isAlive() && level.canSeeSky(entity.blockPosition()));
        if (!targets.isEmpty()) return targets.get(level.random.nextInt(targets.size())).blockPosition();
        return surface.getY() == -1 ? surface.above(2) : surface;
    }
}
