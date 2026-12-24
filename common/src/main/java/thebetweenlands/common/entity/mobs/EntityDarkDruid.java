package thebetweenlands.common.entity.mobs;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.entity.ai.EntityAIDruidTeleport;
import thebetweenlands.common.entity.ai.EntityAIHurtByTargetDruid;
import thebetweenlands.common.entity.ai.EntityAINearestAttackableTargetDruid;
import thebetweenlands.common.network.clientbound.MobEffectPayload.Effect;
import thebetweenlands.common.registries.SoundRegistry;

public class EntityDarkDruid extends EntityModelMob {
    private MeleeAttackGoal melee;
    private int attackCounter;
    private int attackDelay;
    private int animationTicks;
    private int teleportCooldown;

    public EntityDarkDruid(EntityType<? extends EntityDarkDruid> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.45)
                .add(Attributes.ATTACK_DAMAGE, 5)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.5);
    }

    @Override
    protected void registerGoals() {
        melee = new MeleeAttackGoal(this, 0.6F, true);
        goalSelector.addGoal(2, melee);
        goalSelector.addGoal(6, new EntityAIDruidTeleport(this));
        targetSelector.addGoal(0, new EntityAIHurtByTargetDruid(this));
        targetSelector.addGoal(1, new EntityAINearestAttackableTargetDruid(this));
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || isNoAi()) return;
        LivingEntity target = getTarget();
        if (target != null) {
            if (attackDelay > 0 && attackCounter < 2 && distanceTo(target) < 10) attackDelay--;
            if ((attackDelay <= 0 || attackCounter > 0) && getSensing().hasLineOfSight(target)) {
                if (attackCounter == 0) {
                    if (target.onGround() && !target.isPassenger()) {
                        attackCounter++;
                        goalSelector.removeGoal(melee);
                    }
                } else if (attackCounter < 20) {
                    attackCounter++;
                    push(target, distanceTo(target) <= 4 ? 1.5 : 0, 0.1);
                } else {
                    finishCast();
                    if (!target.isPassenger()) push(target, 0.5, 1.05);
                }
            }
            lookAt(target, 100, 100);
        } else if (attackCounter != 0) {
            finishCast();
        }
        int next = attackCounter >= 2 ? Math.min(8, animationTicks + 1) : Math.max(0, animationTicks - 1);
        if (animationTicks != next) {
            animationTicks = next;
            setAnimationValue("Attack", next / 8F);
        }
        if (teleportCooldown > 0) teleportCooldown--;
    }

    private void finishCast() {
        attackCounter = 0;
        attackDelay = 41 + getRandom().nextInt(81);
        goalSelector.addGoal(2, melee);
    }

    private void push(Entity target, double horizontal, double vertical) {
        Vec3 direction = target.position().subtract(position()).multiply(1, 0, 1).normalize();
        target.setDeltaMovement(direction.scale(horizontal).add(0, vertical, 0));
        target.hurtMarked = true;
    }

    public int getAttackCounter() {
        return attackCounter;
    }

    public boolean canTeleport() {
        return attackCounter < 2 && teleportCooldown == 0;
    }

    public void teleportNearEntity(Entity target) {
        var random = getRandom();
        var level = level();
        Vec3 destination = target.position().add((random.nextDouble() - 0.5) * 6, random.nextInt(3) - 1,
                (random.nextDouble() - 0.5) * 6);
        BlockPos pos = blockPosition();
        if (!level.hasChunkAt(pos)) return;
        while (pos.getY() > 0 && !level.getBlockState(pos.below()).blocksMotion()) pos = pos.below();
        if (pos.getY() <= 0) return;
        teleportCooldown = 40 + random.nextInt(40);
        int delay = 41 + random.nextInt(81);
        var bounds = getBoundingBox().move(destination.subtract(position()));
        if (!level.noCollision(this, bounds) || level.containsAnyLiquid(bounds)) return;
        Effect.DRUID_TELEPORT.send(this);
        playSound(SoundRegistry.DRUID_TELEPORT, 1, 1);
        teleportTo(destination.x, destination.y, destination.z);
        lookAt(target, 100, 100);
        attackDelay = delay;
        Effect.DRUID_TELEPORT.send(this);
        playSound(SoundRegistry.DRUID_TELEPORT, 1, 1);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("Teleport", teleportCooldown);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        teleportCooldown = tag.getInt("Teleport");
    }
}
