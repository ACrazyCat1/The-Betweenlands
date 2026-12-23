package thebetweenlands.common.entity;

import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.ai.EntityAIFlyingWander;
import thebetweenlands.common.entity.ai.EntityAIFollowOwnerBL;
import thebetweenlands.common.entity.ai.EntityAINearestAttackableTargetNonCreature;
import thebetweenlands.common.entity.ai.EntityAISitBL;
import thebetweenlands.common.entity.projectiles.EntityBLArrow;
import thebetweenlands.common.item.LegacyItem;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.ItemRegistry;
import thebetweenlands.common.registries.SoundRegistry;

public final class EntityTameableBL extends TamableAnimal {
    private static final EntityDataAccessor<Integer> VARIANT =
            SynchedEntityData.defineId(EntityTameableBL.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<CompoundTag> ANIMATION =
            SynchedEntityData.defineId(EntityTameableBL.class, EntityDataSerializers.COMPOUND_TAG);

    private final String species;
    private int temper;
    private int despawnTicks;
    private int groundTicks;
    private int strokeTicks;

    public EntityTameableBL(EntityType<? extends EntityTameableBL> type, Level level, String species) {
        super(type, level);
        this.species = species;
        setPersistenceRequired();
        if (species.equals("chiromaw_tame")) {
            setNoGravity(true);
            navigation = new FlyingPathNavigation(this, level);
            moveControl = new FlightMoveControl(this, species);
        }
        if (!level.isClientSide) installGoals();
    }

    public static AttributeSupplier.Builder attributes(String species, double health) {
        var builder = createMobAttributes().add(Attributes.MAX_HEALTH, health);
        return switch (species) {
            case "toad" -> builder.add(Attributes.MOVEMENT_SPEED, 0.05).add(Attributes.ATTACK_DAMAGE, 4);
            case "emberling" -> builder.add(Attributes.MOVEMENT_SPEED, 0.5).add(Attributes.ATTACK_DAMAGE, 3);
            case "tarminion" -> builder.add(Attributes.MOVEMENT_SPEED, 0.5).add(Attributes.ATTACK_DAMAGE, 4)
                    .add(Attributes.FOLLOW_RANGE, 32);
            case "chiromaw_tame" -> builder.add(Attributes.MOVEMENT_SPEED, 0.2).add(Attributes.ATTACK_DAMAGE, 2)
                    .add(Attributes.FOLLOW_RANGE, 32);
            default -> throw new IllegalArgumentException(species);
        };
    }

    private void installGoals() {
        if (!species.equals("emberling")) goalSelector.addGoal(0, new FloatGoal(this));
        switch (species) {
            case "toad" -> {
                goalSelector.addGoal(1, new PanicGoal(this, 1));
                goalSelector.addGoal(2, new RandomStrollGoal(this, 1));
                goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 6));
                goalSelector.addGoal(4, new RandomLookAroundGoal(this));
                return;
            }
            case "tarminion" -> {
                goalSelector.addGoal(1, new MeleeAttackGoal(this, 1, true));
                goalSelector.addGoal(2, new EntityAIFollowOwnerBL(this, 1, 3, 40));
                goalSelector.addGoal(3, new RandomStrollGoal(this, 0.5));
                hostileTargets(3, 10, false, false);
            }
            case "emberling" -> {
                goalSelector.addGoal(0, new FlameBreath());
                goalSelector.addGoal(1, new EntityAISitBL(this));
                goalSelector.addGoal(2, new MeleeAttackGoal(this, 0.65, false));
                goalSelector.addGoal(3, new EntityAIFollowOwnerBL(this, 0.6, 10, 2));
                goalSelector.addGoal(4, new RandomStrollGoal(this, 0.6));
                goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 8));
                goalSelector.addGoal(5, new RandomLookAroundGoal(this));
                hostileTargets(0, 0, false, true);
            }
            case "chiromaw_tame" -> {
                goalSelector.addGoal(1, new EntityAISitBL(this));
                goalSelector.addGoal(2, new BarbAttack());
                goalSelector.addGoal(3, new EntityAIFollowOwnerBL(this, 1, 10, 2));
                goalSelector.addGoal(4, new AvoidEntityGoal<>(this, Mob.class, 4, 0.75, 0.75,
                        other -> other.getType().getCategory() == MobCategory.MONSTER));
                goalSelector.addGoal(5, new MeleeAttackGoal(this, 0.5, true));
                goalSelector.addGoal(6, new EntityAIFlyingWander(this, 0.5));
                goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6));
                goalSelector.addGoal(8, new RandomLookAroundGoal(this));
                hostileTargets(4, 10, true, false);
            }
        }
        int first = species.equals("tarminion") ? 0 : 1;
        targetSelector.addGoal(first, new OwnerHurtByTargetGoal(this));
        targetSelector.addGoal(first + 1, new OwnerHurtTargetGoal(this));
        var retaliate = new HurtByTargetGoal(this) {
            @Override
            protected void alertOther(Mob ally, LivingEntity attacker) {
                if (ally.getType() == getType()) super.alertOther(ally, attacker);
            }
        };
        targetSelector.addGoal(first + 2, first == 0 ? retaliate : retaliate.setAlertOthers());
    }

    private void hostileTargets(int priority, int chance, boolean sight, boolean nearby) {
        targetSelector.addGoal(priority, new EntityAINearestAttackableTargetNonCreature<>(this, Mob.class, chance,
                sight, nearby, other -> other.getType().getCategory() == MobCategory.MONSTER && !isAlliedTo(other)));
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return false;
    }

    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob mate) {
        return null;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(VARIANT, 0);
        builder.define(ANIMATION, new CompoundTag());
    }

    public int variant() {
        return species.equals("emberling") && isInSittingPose() ? 1 : entityData.get(VARIANT);
    }

    public void setLightning(boolean lightning) {
        entityData.set(VARIANT, lightning ? 1 : 0);
    }

    public CompoundTag animation() {
        var pose = entityData.get(ANIMATION).copy();
        if (isInSittingPose()) pose.putBoolean("Sitting", true);
        return pose;
    }

    private void pose(String key, boolean active) {
        var previous = entityData.get(ANIMATION);
        if (previous.getBoolean(key) == active) return;
        var pose = previous.copy();
        pose.putBoolean(key, active);
        entityData.set(ANIMATION, pose);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("Variant", entityData.get(VARIANT));
        tag.put("Animation", entityData.get(ANIMATION).copy());
        if (species.equals("toad")) tag.putInt("Temper", temper);
        if (species.equals("tarminion")) tag.putInt("despawnTicks", despawnTicks);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        entityData.set(VARIANT, tag.getInt("Variant"));
        entityData.set(ANIMATION, tag.getCompound("Animation").copy());
        temper = tag.getInt("Temper");
        despawnTicks = tag.getInt("despawnTicks");
    }

    @Override
    public void tick() {
        super.tick();
        groundTicks = onGround() ? groundTicks + 1 : 0;
        if (strokeTicks > 0) strokeTicks--;
        if (level().isClientSide) return;
        if (species.equals("tarminion") && ++despawnTicks > 7200) hurt(damageSources().generic(), getMaxHealth());
        if (species.equals("chiromaw_tame") && !isPassenger()) {
            if (isInSittingPose()) {
                setDeltaMovement(Vec3.ZERO);
                if (!ceiling(blockPosition())) setOrderedToSit(false);
            } else if (level().getBlockState(blockPosition().below()).isFaceSturdy(level(), blockPosition().below(), Direction.UP)) {
                getMoveControl().setWantedPosition(getX(), getY() + 1, getZ(), 1);
            }
        }
    }

    @Override
    public boolean fireImmune() {
        return "tarminion".equals(species) || "emberling".equals(species) || super.fireImmune();
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        var stack = player.getItemInHand(hand);
        if (species.equals("toad")) return feedToad(player, stack);
        if (species.equals("emberling")) {
            boolean nugget = misc(stack, 42);
            if (isTame() && (nugget || stack.is(ItemRegistry.OCTINE_INGOT.get())) && getHealth() < getMaxHealth()) {
                return feed(player, stack, nugget ? 10 : getMaxHealth());
            }
            if (isOwnedBy(player)) {
                if (!level().isClientSide) {
                    setOrderedToSit(!isInSittingPose());
                    setJumping(false);
                    getNavigation().stop();
                    setTarget(null);
                }
                return InteractionResult.sidedSuccess(level().isClientSide);
            }
        }
        if (species.equals("chiromaw_tame")) {
            if (stack.is(ItemRegistry.SNAIL_FLESH_RAW.get()) && getHealth() < getMaxHealth()) return feed(player, stack, 5);
            if (stack.is(ItemRegistry.NET.get())) return InteractionResult.PASS;
            if (isOwnedBy(player) && hand == InteractionHand.MAIN_HAND) {
                if (!level().isClientSide) perch(player);
                return InteractionResult.sidedSuccess(level().isClientSide);
            }
        }
        return super.mobInteract(player, hand);
    }

    private static boolean misc(ItemStack stack, int meta) {
        return stack.is(ItemRegistry.ITEMS_MISC.get()) && LegacyItem.metadata(stack) == meta;
    }

    private InteractionResult feed(Player player, ItemStack stack, float amount) {
        if (!level().isClientSide) {
            heal(amount);
            stack.consume(1, player);
            if (species.equals("emberling") && getHealth() == getMaxHealth()) {
                playSound(SoundRegistry.EMBERLING_LIVING, 1, 0.75F);
            }
            level().broadcastEntityEvent(this, (byte) 7);
        }
        return InteractionResult.sidedSuccess(level().isClientSide);
    }

    private InteractionResult feedToad(Player player, ItemStack stack) {
        boolean wings = misc(stack, 3);
        if (!isVehicle() && isTame() && (!wings || getHealth() >= getMaxHealth()) && !player.isShiftKeyDown()) {
            if (!level().isClientSide) player.startRiding(this);
        } else if (wings && !isTame()) {
            if (!level().isClientSide) {
                temper += random.nextInt(4) + 1;
                if (temper >= 30) {
                    tame(player);
                    temper = 0;
                }
                level().broadcastEntityEvent(this, (byte) (isTame() ? 7 : 6));
                stack.consume(1, player);
            }
        } else if (wings && getHealth() < getMaxHealth()) {
            if (!level().isClientSide) {
                level().broadcastEntityEvent(this, (byte) 6);
                heal(4);
                stack.shrink(1);
            }
        } else return InteractionResult.PASS;
        return InteractionResult.sidedSuccess(level().isClientSide);
    }

    private boolean ceiling(BlockPos pos) {
        var above = pos.above();
        return level().getBlockState(above).isFaceSturdy(level(), above, Direction.DOWN);
    }

    private void perch(Player player) {
        setYRot(player.getYRot());
        setTarget(null);
        if (!isPassenger()) {
            if (!player.isVehicle()) {
                setOrderedToSit(false);
                setInSittingPose(false);
                playSound(SoundRegistry.CHIROMAW_MATRIARCH_LAND, 0.25F, 1.5F);
                startRiding(player, true);
            }
            return;
        }
        if (!level().noBlockCollision(this, getBoundingBox())) {
            player.displayClientMessage(Component.translatable("chat.chiromaw_tame.obstructed"), true);
            return;
        }
        BlockPos center = getVehicle().blockPosition();
        playSound(SoundRegistry.CHIROMAW_MATRIARCH_RELEASE, 0.5F, 1);
        stopRiding();
        BlockPos closest = null;
        double distance = Double.MAX_VALUE;
        for (int y = 2; y <= 4; y++) {
            for (int x = -1; x <= 1; x++) {
                for (int z = -1; z <= 1; z++) {
                    BlockPos pos = center.offset(x, y, z);
                    double d = position().distanceToSqr(Vec3.atCenterOf(pos));
                    if (d < distance && level().isEmptyBlock(pos) && ceiling(pos)) {
                        closest = pos;
                        distance = d;
                    }
                }
            }
        }
        if (closest != null) {
            setOrderedToSit(true);
            setInSittingPose(true);
            setPos(closest.getX() + 0.5, closest.getY() + 1 - getBbHeight(), closest.getZ() + 0.5);
            getNavigation().stop();
            setDeltaMovement(Vec3.ZERO);
            hurtMarked = true;
            setZza(0);
            setXxa(0);
            setYya(0);
        }
    }

    @Override
    public LivingEntity getControllingPassenger() {
        return "toad".equals(species) && getFirstPassenger() instanceof Player rider ? rider : null;
    }

    @Override
    protected void tickRidden(Player rider, Vec3 input) {
        super.tickRidden(rider, input);
        setRot(rider.getYRot(), rider.getXRot() * 0.5F);
        yHeadRot = yBodyRot = getYRot();
        float forward = rider.zza > 0 ? rider.zza : rider.zza * 0.25F;
        float strafe = rider.xxa * 0.5F;
        double yaw = Math.toRadians(getYRot());
        Vec3 ahead = new Vec3(-Math.sin(yaw), 0, Math.cos(yaw));
        Vec3 side = new Vec3(Math.cos(yaw), 0, Math.sin(yaw));
        if (!isInWater() || level().getFluidState(blockPosition().above()).isEmpty()) {
            if (groundTicks > 4 && forward != 0) {
                setDeltaMovement(getDeltaMovement().add(0, 0.5, 0).add(ahead.scale(forward / 1.5)).add(side.scale(strafe / 2)));
            }
        } else {
            if (getDeltaMovement().y < 0) setDeltaMovement(getDeltaMovement().multiply(1, 0.05, 1));
            setDeltaMovement(getDeltaMovement().add(0, 0.02, 0));
            if (horizontalCollision) {
                setDeltaMovement(getDeltaMovement().add(0, 0.2, 0));
                strokeTicks = 0;
            }
            if (forward > 0 && strokeTicks == 0) {
                setDeltaMovement(getDeltaMovement().add(ahead.scale(forward / 1.25)).add(side.scale(strafe / 1.25)));
                strokeTicks = 20;
            }
        }
        if (forward > 0) setDeltaMovement(getDeltaMovement().add(ahead.scale(0.05)));
    }

    @Override
    protected Vec3 getRiddenInput(Player rider, Vec3 input) {
        return Vec3.ZERO;
    }

    private final class FlameBreath extends Goal {
        private LivingEntity victim;
        private int ticks;
        private int shots;

        FlameBreath() {
            setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP));
        }

        @Override
        public boolean canUse() {
            victim = getTarget();
            if (victim == null || isInWater() || isInSittingPose() || !onGround()) return false;
            double distance = distanceToSqr(victim);
            return distance >= 4 && distance <= 25 && random.nextInt(8) == 0;
        }

        @Override public boolean requiresUpdateEveryTick() { return true; }
        @Override public boolean canContinueToUse() { return shots >= 0 && lastHurtByPlayerTime <= 40; }

        @Override
        public void start() {
            shots = ticks = 0;
            playSound(SoundRegistry.EMBERLING_FLAMES, 1, 1);
        }

        @Override
        public void stop() {
            shots = -1;
            pose("FlameAttack", false);
        }

        @Override
        public void tick() {
            if (shots < 0) return;
            pose("FlameAttack", true);
            getLookControl().setLookAt(victim, 30, 30);
            if (++ticks % 5 != 0) return;
            double angle = Mth.atan2(victim.getZ() - getZ(), victim.getX() - getX());
            shots++;
            var pos = BlockPos.containing(getX() + Math.cos(angle) * shots, getY(), getZ() + Math.sin(angle) * shots);
            if (victim.getBoundingBox().intersects(new AABB(pos)) && !victim.isOnFire()) victim.igniteForSeconds(5);
            if (shots >= Mth.floor(distanceTo(victim)) || shots >= 4) stop();
        }
    }

    private final class BarbAttack extends Goal {
        private int timer;

        @Override public boolean requiresUpdateEveryTick() { return true; }
        @Override public boolean canUse() { return getTarget() != null && !isInSittingPose(); }
        @Override public void start() { timer = 0; }
        @Override public void stop() { pose("Attacking", false); }

        @Override
        public void tick() {
            LivingEntity victim = getTarget();
            if (victim == null) return;
            double distance = distanceToSqr(victim);
            if (distance < 576 && distance > 25 && hasLineOfSight(victim)) {
                if (++timer == 20) {
                    fireBarb(victim);
                    timer = -20;
                }
            } else if (timer > 0) timer--;
            pose("Attacking", timer > 10);
        }
    }

    private void fireBarb(LivingEntity target) {
        var arrow = (EntityBLArrow) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("bl_arrow")).create(level());
        arrow.launch(this, target, variant() == 1);
        level().addFreshEntity(arrow);
        playSound(SoundRegistry.CHIROMAW_MATRIARCH_BARB_FIRE, 0.5F, 1 + (random.nextFloat() - random.nextFloat()) * 0.8F);
    }
}
