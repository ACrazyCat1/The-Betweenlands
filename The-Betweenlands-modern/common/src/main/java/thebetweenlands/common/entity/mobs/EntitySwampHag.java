package thebetweenlands.common.entity.mobs;

import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.BreakDoorGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.MoveTowardsRestrictionGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.registries.BlockRegistry;

public class EntitySwampHag extends Monster {
    private static final EntityDataAccessor<Byte> TALK_SOUND =
            SynchedEntityData.defineId(EntitySwampHag.class, EntityDataSerializers.BYTE);
    private static final EntityDataAccessor<Boolean> JAW_MOVING =
            SynchedEntityData.defineId(EntitySwampHag.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> THROWING =
            SynchedEntityData.defineId(EntitySwampHag.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> THROW_TIMER =
            SynchedEntityData.defineId(EntitySwampHag.class, EntityDataSerializers.INT);

    private static final ResourceLocation WIGHT = BlockRegistry.id("wight");
    private static final ResourceLocation TINY_SLUDGE_WORM = BlockRegistry.id("tiny_sludge_worm");
    private static final SoundEvent[] LIVING_SOUNDS = {
            sound("swamp_hag_living_1"), sound("swamp_hag_living_2"),
            sound("swamp_hag_living_3"), sound("swamp_hag_living_4")
    };
    private static final SoundEvent HURT_SOUND = sound("swamp_hag_hurt");
    private static final SoundEvent DEATH_SOUND = sound("swamp_hag_death");
    private static final SoundEvent PULL_SOUND = sound("slingshot_charge");
    private static final SoundEvent THROW_SOUND = sound("worm_throw");
    private static final int PULL_TICKS = 90;
    private static final int THROW_END = 102;

    private int jawTicks;
    private float jawPhase;
    private float jawVelocity = 1.0F;
    private float jawAngle;
    private boolean playPullSound;
    private int pathingCooldown;

    public EntitySwampHag(EntityType<? extends EntitySwampHag> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return createMonsterAttributes()
                .add(Attributes.MOVEMENT_SPEED, 0.2D)
                .add(Attributes.MAX_HEALTH, 40.0D)
                .add(Attributes.ATTACK_DAMAGE, 4.0D)
                .add(Attributes.FOLLOW_RANGE, 35.0D);
    }

    @Override
    protected void registerGoals() {
        ((GroundPathNavigation) getNavigation()).setCanOpenDoors(true);
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new BreakDoorGoal(this, difficulty -> difficulty == Difficulty.HARD));
        goalSelector.addGoal(2, new ThrowWormGoal());
        goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.0D, true));
        goalSelector.addGoal(4, new MoveTowardsRestrictionGoal(this, 1.0D));
        goalSelector.addGoal(5, new RandomStrollGoal(this, 0.75D));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0F));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));

        targetSelector.addGoal(0, new RetaliateGoal());
        targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Villager.class, false));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(TALK_SOUND, (byte) 0);
        builder.define(JAW_MOVING, false);
        builder.define(THROWING, false);
        builder.define(THROW_TIMER, 0);
    }

    @Override
    public int getMaxSpawnClusterSize() {
        return 3;
    }

    @Override
    public float getWalkTargetValue(BlockPos pos, LevelReader level) {
        return 0.5F;
    }

    @Override
    public boolean isWithinMeleeAttackRange(LivingEntity target) {
        float reach = getBbWidth() * 2.0F;
        return distanceToSqr(target) <= reach * reach + target.getBbWidth();
    }

    @Override
    protected SoundEvent getAmbientSound() {
        int index = random.nextInt(LIVING_SOUNDS.length);
        startJawAnimation(index + 1);
        return resolveSound(LIVING_SOUNDS[index]);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        startJawAnimation(4);
        return resolveSound(HURT_SOUND);
    }

    @Override
    protected SoundEvent getDeathSound() {
        startJawAnimation(4);
        return resolveSound(DEATH_SOUND);
    }

    private static SoundEvent sound(String path) {
        return SoundEvent.createVariableRangeEvent(BlockRegistry.id(path));
    }

    private static SoundEvent resolveSound(SoundEvent sound) {
        return BuiltInRegistries.SOUND_EVENT.getOptional(sound.getLocation()).orElse(sound);
    }

    private void startJawAnimation(int soundIndex) {
        if (!level().isClientSide) {
            entityData.set(TALK_SOUND, (byte) soundIndex);
            entityData.set(JAW_MOVING, true);
            jawTicks = 20;
        }
    }

    public float getJawAngle() {
        return jawAngle;
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide) {
            updateJawAnimation();
        } else {
            if (jawTicks > 0 && --jawTicks == 0) {
                entityData.set(JAW_MOVING, false);
            }
            if (isRidingMummy()) {
                updateThrowTimer();
            }
        }
    }

    private void updateJawAnimation() {
        if (!entityData.get(JAW_MOVING)) {
            jawPhase = 0.0F;
            jawVelocity = 1.0F;
            jawAngle = 0.0F;
            return;
        }
        int soundIndex = entityData.get(TALK_SOUND);
        boolean slow = soundIndex == 3 || soundIndex == 4;
        float speed = slow ? 0.4F : 2.0F;
        float amplitude = slow ? 1.2F : 0.1F;
        jawVelocity = Math.max(jawVelocity, speed) * 0.8F;
        jawPhase += jawVelocity * 0.5F;
        jawAngle = (Mth.sin(jawPhase) + 0.5F) * speed * amplitude;
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        LivingEntity target = getTarget();
        if (target == null || !hasWightPassenger()) {
            return;
        }
        if (pathingCooldown > 0) {
            pathingCooldown--;
        } else if (!getNavigation().moveTo(target, 1.0D)) {
            pathingCooldown = 20;
        }
    }

    private boolean hasWightPassenger() {
        for (Entity passenger : getIndirectPassengers()) {
            if (WIGHT.equals(BuiltInRegistries.ENTITY_TYPE.getKey(passenger.getType()))) {
                return true;
            }
        }
        return false;
    }

    public boolean isRidingMummy() {
        return getVehicle() instanceof PeatMummyMount;
    }

    public boolean isMummyMountReady() {
        return getVehicle() instanceof PeatMummyMount mummy && mummy.isSpawningFinished();
    }

    @Override
    public Vec3 getVehicleAttachmentPoint(Entity vehicle) {
        Vec3 attachment = super.getVehicleAttachmentPoint(vehicle);
        return vehicle instanceof PeatMummyMount mummy && !mummy.isSpawningFinished()
                ? attachment.add(0.0D, 0.4D, 0.0D) : attachment;
    }

    @Override
    public boolean hurt(DamageSource source, float damage) {
        return !(source.is(DamageTypes.IN_WALL) && isRidingMummy()) && super.hurt(source, damage);
    }

    public int getThrowTimer() {
        return entityData.get(THROW_TIMER);
    }

    private void updateThrowTimer() {
        int timer = getThrowTimer();
        boolean throwing = entityData.get(THROWING);
        if (getTarget() != null) {
            if (timer < PULL_TICKS && !throwing) {
                timer++;
            } else if (timer >= PULL_TICKS && timer < 101 && throwing) {
                timer = Math.min(THROW_END, timer + 2);
            }
        } else if (timer > 0 && !throwing) {
            timer--;
        }
        entityData.set(THROW_TIMER, timer);
        if (timer == 0) {
            playPullSound = true;
        } else if (timer < PULL_TICKS && playPullSound) {
            playSound(resolveSound(PULL_SOUND), 1.0F, 1.0F);
            playPullSound = false;
        }
    }

    /** Implemented by the Peat Mummy so its rider can track its emergence. */
    public interface PeatMummyMount {
        boolean isSpawningFinished();
    }

    private final class RetaliateGoal extends TargetGoal {
        private final TargetingConditions conditions = TargetingConditions.forCombat().ignoreLineOfSight();
        private int lastHurtTimestamp;

        private RetaliateGoal() {
            super(EntitySwampHag.this, false);
            setFlags(EnumSet.of(Flag.TARGET));
        }

        @Override
        public boolean canUse() {
            LivingEntity attacker = getLastHurtByMob();
            return attacker != null && getLastHurtByMobTimestamp() != lastHurtTimestamp
                    && canAttack(attacker, conditions);
        }

        @Override
        public void start() {
            LivingEntity attacker = getLastHurtByMob();
            lastHurtTimestamp = getLastHurtByMobTimestamp();
            targetMob = attacker;
            setTarget(attacker);
            double range = getFollowDistance();
            AABB area = new AABB(getX(), getY(), getZ(), getX() + 1, getY() + 1, getZ() + 1)
                    .inflate(range, 10.0D, range);
            for (EntitySwampHag ally : level().getEntitiesOfClass(EntitySwampHag.class, area)) {
                if (ally != EntitySwampHag.this && ally != attacker && ally.getClass() == EntitySwampHag.this.getClass()
                        && ally.getTarget() == null && !ally.isAlliedTo(attacker)) {
                    ally.setTarget(attacker);
                }
            }
            super.start();
        }

        @Override
        public void stop() {
            targetMob = null;
        }
    }

    private final class ThrowWormGoal extends Goal {
        private LivingEntity target;

        private ThrowWormGoal() {
            setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP));
        }

        @Override
        public boolean canUse() {
            target = getTarget();
            if (!isMummyMountReady() || target == null
                    || !BuiltInRegistries.ENTITY_TYPE.containsKey(TINY_SLUDGE_WORM)) {
                return false;
            }
            double distance = distanceToSqr(target);
            return distance >= 16.0D && distance <= 1024.0D && getThrowTimer() >= PULL_TICKS
                    && getSensing().hasLineOfSight(target);
        }

        @Override
        public boolean canContinueToUse() {
            return target != null && lastHurtByPlayerTime <= 40 && getThrowTimer() >= PULL_TICKS
                    && isRidingMummy() && getSensing().hasLineOfSight(target);
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void tick() {
            if (target == null) {
                return;
            }
            entityData.set(THROWING, true);
            lookAt(target, 30.0F, 30.0F);
            getLookControl().setLookAt(target, 30.0F, 30.0F);
            if (getThrowTimer() == PULL_TICKS) {
                launchWorm(target);
            } else if (getThrowTimer() == THROW_END) {
                entityData.set(THROWING, false);
                entityData.set(THROW_TIMER, 0);
                playPullSound = true;
                stop();
            }
        }

        @Override
        public void stop() {
            target = null;
        }

        private void launchWorm(LivingEntity victim) {
            Entity worm = BuiltInRegistries.ENTITY_TYPE.get(TINY_SLUDGE_WORM).create(level());
            if (worm == null) {
                return;
            }
            worm.setPos(getX(), getEyeY() - 0.1F, getZ());
            double x = victim.getX() - getX();
            double z = victim.getZ() - getZ();
            double horizontal = Mth.sqrt((float) (x * x + z * z));
            double y = victim.getBoundingBox().minY + victim.getBbHeight() / 2.0F
                    - (getY() + getBbHeight() / 2.0F) + horizontal * 0.2D;
            Vec3 velocity = new Vec3(x, y, z).normalize().scale(1.6F);
            worm.setDeltaMovement(velocity);
            worm.setYRot((float) (Mth.atan2(x, z) * Mth.RAD_TO_DEG));
            worm.setXRot((float) (Mth.atan2(y, horizontal) * Mth.RAD_TO_DEG));
            worm.setOldPosAndRot();
            level().addFreshEntity(worm);
            var random = level().getRandom();
            playSound(resolveSound(THROW_SOUND), 1.0F, 1.0F + (random.nextFloat() - random.nextFloat()) * 0.8F);
            playPullSound = true;
        }
    }
}
