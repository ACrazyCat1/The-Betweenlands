package thebetweenlands.common.entity.mobs;

import java.util.Comparator;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelObject;
import thebetweenlands.common.registries.BlockRegistry;

public class EntityFortressBossTeleporter extends EntityModelObject {
    private Vec3 teleportDestination;
    private BlockPos bossSpawnPosition;
    private boolean spawnedBoss;
    private Player target;
    private int teleportTicks;

    public EntityFortressBossTeleporter(EntityType<? extends EntityFortressBossTeleporter> type, Level level) {
        super(type, level, "fortress_boss_teleporter");
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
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
            target.stopRiding();
            target.teleportTo(teleportDestination.x, teleportDestination.y, teleportDestination.z);
            if (!spawnedBoss && bossSpawnPosition != null) spawnBoss();
            teleportTicks = 0;
            target = null;
        }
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
}
