package thebetweenlands.common.entity.mobs;

import java.util.Comparator;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelObject;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.SoundRegistry;

public class EntityFortressBossTeleporter extends EntityModelObject {
    private static final EntityDataAccessor<Integer> TARGET_ID = SynchedEntityData.defineId(
            EntityFortressBossTeleporter.class, EntityDataSerializers.INT);
    private Vec3 teleportDestination;
    private BlockPos bossSpawnPosition;
    private boolean spawnedBoss;
    private Player target;
    private int teleportTicks;

    public EntityFortressBossTeleporter(EntityType<? extends EntityFortressBossTeleporter> type, Level level) {
        super(type, level, "fortress_boss_teleporter");
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(TARGET_ID, -1);
    }

    public Player getTarget() {
        return level().getEntity(entityData.get(TARGET_ID)) instanceof Player player ? player : null;
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide) {
            Player tracked = getTarget();
            if (tracked == null) teleportTicks = 0;
            else {
                if (teleportTicks == 0) {
                    level().playLocalSound(getX(), getY(), getZ(), SoundRegistry.FORTRESS_TELEPORT,
                            SoundSource.HOSTILE, 1, 1, false);
                    for (int i = 0; i < 60; i++) spawnSmokeParticle();
                }
                teleportTicks = Math.min(75, teleportTicks + 1);
            }
            if (level().getNearestPlayer(this, 8) != null) spawnSmokeParticle();
            return;
        }
        Player closest = level().getNearestPlayer(this, 8);
        if (closest != null && closest.hasLineOfSight(this)) {
            Vec3 diff = closest.getEyePosition().subtract(getBoundingBox().getCenter());
            setYRot((float) Math.toDegrees(Math.atan2(-diff.x, diff.z)));
            setXRot((float) -Math.toDegrees(Math.atan2(diff.y, diff.horizontalDistance())));
        }
        if (teleportDestination == null || level().getDifficulty() == Difficulty.PEACEFUL) {
            target = null;
        } else if (target == null) {
            target = level().getEntitiesOfClass(Player.class, getBoundingBox().inflate(6), this::isLookingAt)
                    .stream().min(Comparator.comparingDouble(this::distanceToSqr)).orElse(null);
        } else if (!isLookingAt(target)) {
            target = null;
        }
        if (target == null) {
            teleportTicks = 0;
        } else if (++teleportTicks > 75) {
            if (target instanceof ServerPlayer player) {
                ((ServerLevel) level()).sendParticles(player, ParticleTypes.PORTAL, true, getX(), getY(0.5), getZ(),
                        60, 0.5, 0.5, 0.5, 0.1);
            }
            target.stopRiding();
            target.teleportTo(teleportDestination.x, teleportDestination.y, teleportDestination.z);
            if (!spawnedBoss && bossSpawnPosition != null) spawnBoss();
            teleportTicks = 0;
            target = null;
        }
        entityData.set(TARGET_ID, target == null ? -1 : target.getId());
    }

    private void spawnSmokeParticle() {
        level().addParticle(ParticleTypes.PORTAL, getX(), getY(0.5), getZ(),
                (random.nextFloat() - 0.5) / 2.5, (random.nextFloat() - 0.5) / 2.5, (random.nextFloat() - 0.5) / 2.5);
    }

    private boolean isLookingAt(Player player) {
        if (!player.isAlive() || player.isSpectator() || player.level() != level() || distanceTo(player) > 6
                || !player.hasLineOfSight(this)) return false;
        Vec3 diff = getBoundingBox().getCenter().subtract(player.getEyePosition());
        return player.getLookAngle().dot(diff.normalize()) > 1 - (0.01 + Math.pow(getTeleportProgress(), 3) / 10) / diff.length();
    }

    public float getTeleportProgress() {
        return teleportTicks / 75F;
    }

    public void setTeleportDestination(Vec3 destination) {
        teleportDestination = destination;
    }

    public void setBossSpawnPosition(BlockPos position) {
        bossSpawnPosition = position;
    }

    protected void spawnBoss() {
        var boss = (EntityFortressBoss) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("fortress_boss")).create(level());
        if (boss == null) return;
        boss.setPos(Vec3.atCenterOf(bossSpawnPosition));
        boss.setAnchor(bossSpawnPosition, 6);
        spawnedBoss = level().addFreshEntity(boss);
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (teleportDestination != null) {
            tag.putDouble("destinationX", teleportDestination.x);
            tag.putDouble("destinationY", teleportDestination.y);
            tag.putDouble("destinationZ", teleportDestination.z);
        }
        if (bossSpawnPosition != null) {
            tag.putDouble("bossSpawnX", bossSpawnPosition.getX());
            tag.putDouble("bossSpawnY", bossSpawnPosition.getY());
            tag.putDouble("bossSpawnZ", bossSpawnPosition.getZ());
        }
        tag.putBoolean("spawnedBoss", spawnedBoss);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("destinationX")) teleportDestination = new Vec3(tag.getDouble("destinationX"),
                tag.getDouble("destinationY"), tag.getDouble("destinationZ"));
        if (tag.contains("bossSpawnX")) bossSpawnPosition = BlockPos.containing(tag.getDouble("bossSpawnX"),
                tag.getDouble("bossSpawnY"), tag.getDouble("bossSpawnZ"));
        spawnedBoss = tag.getBoolean("spawnedBoss");
    }

    @Override public boolean isPickable() { return false; }
    @Override public boolean hurt(DamageSource source, float amount) { return false; }
}
