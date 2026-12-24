package thebetweenlands.common.entity.mobs;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelMob;

public class EntityDragonFly extends EntityModelMob {
    private BlockPos spawnPos, currentFlightTarget;
    private boolean flying = true;

    public EntityDragonFly(EntityType<? extends EntityDragonFly> type, Level level) {
        super(type, level);
        setNoGravity(true);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.9)
                .add(Attributes.FOLLOW_RANGE, 16);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new LookAtPlayerGoal(this, Player.class, 6));
        goalSelector.addGoal(2, new RandomLookAroundGoal(this));
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (spawnPos == null) spawnPos = blockPosition();
        if (isNoAi() || isPassenger()) return;
        if (random.nextInt(200) == 0) flying = !flying;
        if (isInWater() || level().getNearestPlayer(this, 4) != null || level().containsAnyLiquid(getBoundingBox().inflate(0, 1, 0))) flying = true;
        setNoGravity(flying);
        if (!flying) {
            if (getDeltaMovement().y < 0) setDeltaMovement(getDeltaMovement().multiply(1, 0.6, 1));
            return;
        }
        if (currentFlightTarget == null || !level().isEmptyBlock(currentFlightTarget)
                || random.nextInt(30) == 0 || currentFlightTarget.distSqr(blockPosition()) < 64) {
            var target = blockPosition().offset(random.nextInt(7) - random.nextInt(7), random.nextInt(6) - 1,
                    random.nextInt(7) - random.nextInt(7));
            if (target.distSqr(spawnPos) > 1024) target = spawnPos.offset(random.nextInt(16) - random.nextInt(16),
                    random.nextInt(10) - 5, random.nextInt(16) - random.nextInt(16));
            if (!level().hasChunkAt(target) || !level().isEmptyBlock(target)) return;
            currentFlightTarget = target;
        }
        Vec3 delta = Vec3.atCenterOf(currentFlightTarget).subtract(position());
        Vec3 velocity = getDeltaMovement().lerp(new Vec3(Math.signum(delta.x) * 0.5, Math.signum(delta.y) * 0.7,
                Math.signum(delta.z) * 0.5), 0.1);
        setDeltaMovement(velocity);
        setYRot((float) Math.toDegrees(Math.atan2(velocity.z, velocity.x)) - 90);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("flying", flying);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("flying")) flying = tag.getBoolean("flying");
    }
}
