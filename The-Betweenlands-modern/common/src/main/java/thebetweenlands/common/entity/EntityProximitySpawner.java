package thebetweenlands.common.entity;

import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public abstract class EntityProximitySpawner extends EntityModelMob {
    protected EntityProximitySpawner(EntityType<? extends EntityProximitySpawner> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MOVEMENT_SPEED, 0).add(Attributes.MAX_HEALTH, health);
    }

    protected abstract float getProximityHorizontal();
    protected abstract float getProximityVertical();
    protected abstract boolean canSneakPast();
    protected abstract boolean checkSight();
    protected abstract Entity getEntitySpawned();
    protected abstract int getEntitySpawnCount();
    protected abstract boolean isSingleUse();
    protected abstract int maxUseCount();

    protected void performPreSpawnaction(Entity target, Entity spawned) {
        spawned.setPos(Vec3.atBottomCenterOf(blockPosition()));
    }

    protected void performPostSpawnaction(Entity target, Entity spawned) {}

    protected AABB proximityBox() {
        return new AABB(blockPosition()).inflate(getProximityHorizontal(), getProximityVertical(), getProximityHorizontal());
    }

    protected void checkArea() {
        if (level().isClientSide || level().getDifficulty() == Difficulty.PEACEFUL) return;
        for (Player player : level().getEntitiesOfClass(Player.class, proximityBox())) {
            if (player.isSpectator() || player.isCreative()) continue;
            if (canSneakPast() && player.isShiftKeyDown() || checkSight() && !hasLineOfSight(player)) return;
            for (int count = 0; count < getEntitySpawnCount(); count++) {
                Entity spawn = getEntitySpawned();
                if (spawn == null) continue;
                performPreSpawnaction(player, spawn);
                if (!spawn.isRemoved()) level().addFreshEntity(spawn);
                performPostSpawnaction(player, spawn);
            }
            if (isSingleUse()) {
                discard();
                return;
            }
        }
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return false;
    }
}
