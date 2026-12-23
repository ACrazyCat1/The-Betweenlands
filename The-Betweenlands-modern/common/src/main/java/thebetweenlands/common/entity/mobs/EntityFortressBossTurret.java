package thebetweenlands.common.entity.mobs;

import java.util.Comparator;
import java.util.UUID;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.registries.BlockRegistry;

public class EntityFortressBossTurret extends EntityModelMob {
    private int attackTicks;
    private int attackDelay = 40;
    private boolean deflectable;
    private UUID targetId;

    public EntityFortressBossTurret(EntityType<? extends EntityFortressBossTurret> type, Level level) {
        super(type, level);
        setNoGravity(true);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0);
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        setDeltaMovement(Vec3.ZERO);
        Entity owner = getOwner();
        if (level().getDifficulty() == Difficulty.PEACEFUL || owner != null && !owner.isAlive()) {
            discard();
            return;
        }
        if (getTarget() == null && targetId != null && ((ServerLevel) level()).getEntity(targetId) instanceof LivingEntity living) {
            setTarget(living);
        }
        if (getTarget() == null || !getTarget().isAlive()) {
            setTarget(level().getEntitiesOfClass(Player.class, getBoundingBox().inflate(16), player -> !player.isSpectator())
                    .stream().min(Comparator.comparingDouble(this::distanceToSqr)).orElse(null));
        }
        LivingEntity target = getTarget();
        if (target == null) {
            attackTicks = 0;
            return;
        }
        lookAt(target, 360, 360);
        if (++attackTicks > attackDelay) {
            Vec3 center = target.getBoundingBox().getCenter();
            if (owner == null || owner.getBoundingBox().clip(position(), center).isEmpty()) {
                var bullet = (EntityFortressBossProjectile) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("fortress_boss_projectile")).create(level());
                if (bullet != null) {
                    bullet.setOwner(owner);
                    bullet.setDeflectable(deflectable);
                    bullet.setPos(position());
                    bullet.setDeltaMovement(center.subtract(position()).normalize().scale(0.5));
                    level().addFreshEntity(bullet);
                }
            }
            discard();
        }
    }

    private UUID ownerId;

    public void setOwner(Entity owner) {
        ownerId = owner == null ? null : owner.getUUID();
    }

    public Entity getOwner() {
        return ownerId != null && level() instanceof ServerLevel server ? server.getEntity(ownerId) : null;
    }

    public void setAttackDelay(int delay) {
        attackDelay = delay;
    }

    public void setDeflectable(boolean value) {
        deflectable = value;
        setAnimationFlag("Deflectable", value);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (ownerId != null) tag.putUUID("owner", ownerId);
        if (getTarget() != null) tag.putUUID("target", getTarget().getUUID());
        tag.putInt("attackDelay", attackDelay);
        tag.putBoolean("deflectable", deflectable);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        ownerId = tag.hasUUID("owner") ? tag.getUUID("owner") : null;
        targetId = tag.hasUUID("target") ? tag.getUUID("target") : null;
        if (tag.contains("attackDelay")) attackDelay = tag.getInt("attackDelay");
        if (tag.contains("deflectable")) setDeflectable(tag.getBoolean("deflectable"));
    }
}
