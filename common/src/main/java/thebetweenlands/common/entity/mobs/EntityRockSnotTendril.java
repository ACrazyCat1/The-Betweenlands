package thebetweenlands.common.entity.mobs;

import java.util.UUID;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.EntityModelObject;

public class EntityRockSnotTendril extends EntityModelObject {
    private UUID parentId;
    private boolean returning;

    public EntityRockSnotTendril(EntityType<? extends EntityRockSnotTendril> type, Level level) {
        super(type, level, "rock_snot_tendril");
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (!(level() instanceof ServerLevel server)) return;
        if (parentId == null || !(server.getEntity(parentId) instanceof EntityRockSnot parent) || !parent.isAlive()) {
            discard();
            return;
        }
        if (tickCount > 20 || verticalCollision || horizontalCollision) returning = true;
        if (returning) {
            if (getBoundingBox().intersects(parent.getBoundingBox())) {
                var rider = getFirstPassenger();
                if (rider != null && !parent.isVehicle()) rider.startRiding(parent, true);
                discard();
                return;
            }
            setDeltaMovement(parent.getBoundingBox().getCenter().subtract(position()).normalize().scale(0.25));
        }
        move(MoverType.SELF, getDeltaMovement());
        if (!returning && !parent.isVehicle()) {
            for (LivingEntity victim : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox())) {
                if (victim == parent || victim.isPassenger() || !parent.canAttack(victim)) continue;
                if (victim instanceof Player && parent.lootState().getBoolean("placed_by_player")) continue;
                if (victim.startRiding(this, true)) {
                    returning = true;
                    break;
                }
            }
        }
    }

    public void shoot(EntityRockSnot parent, LivingEntity target) {
        parentId = parent.getUUID();
        setPos(parent.getBoundingBox().getCenter());
        setDeltaMovement(target.getBoundingBox().getCenter().subtract(position()).normalize().scale(0.3));
    }

    public boolean belongsTo(EntityRockSnot parent) {
        return parent.getUUID().equals(parentId);
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (parentId != null) tag.putUUID("Parent", parentId);
        tag.putBoolean("Returning", returning);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.hasUUID("Parent")) parentId = tag.getUUID("Parent");
        returning = tag.getBoolean("Returning");
    }
}
