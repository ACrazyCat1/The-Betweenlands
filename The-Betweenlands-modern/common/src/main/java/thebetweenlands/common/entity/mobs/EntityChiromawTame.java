package thebetweenlands.common.entity.mobs;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetPassengersPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityTameableBL;
import thebetweenlands.common.entity.ai.EntityAIFlyingWander;
import thebetweenlands.common.entity.ai.EntityAIFollowOwnerBL;
import thebetweenlands.common.entity.ai.EntityAISitBL;
import thebetweenlands.common.entity.movement.FlightMoveHelper;
import thebetweenlands.common.entity.projectiles.EntityBLArrow;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.ItemRegistry;
import thebetweenlands.common.registries.SoundRegistry;
import thebetweenlands.mixin.JumpInvoker;

public class EntityChiromawTame extends EntityTameableBL {
    public EntityChiromawTame(EntityType<? extends EntityChiromawTame> type, Level level) {
        super(type, level);
        setNoGravity(true);
        navigation = new FlyingPathNavigation(this, level);
        moveControl = new FlightMoveHelper(this);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.2)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.FOLLOW_RANGE, 32);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new EntityAISitBL(this));
        goalSelector.addGoal(2, new AIBarbAttack());
        goalSelector.addGoal(3, new EntityAIFollowOwnerBL(this, 1, 10, 2));
        goalSelector.addGoal(4, new AvoidEntityGoal<>(this, Mob.class, 4, 0.75, 0.75,
                other -> other.getType().getCategory() == MobCategory.MONSTER));
        goalSelector.addGoal(5, new MeleeAttackGoal(this, 0.5, true));
        goalSelector.addGoal(6, new EntityAIFlyingWander(this, 0.5));
        goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6));
        goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        hostileTargets(4, 10, true, false);
        defendOwner(1, true);
    }

    private static final byte DOUBLE_JUMP = 80;
    private int raisedWings;
    private int previousRaisedWings;
    private int previousWingTicks;
    private int wingTicks;
    private boolean jumped;

    // Vanilla broadcasts passenger changes to trackers, excluding the player carrying us.
    @Override
    public boolean startRiding(Entity vehicle, boolean force) {
        if (!super.startRiding(vehicle, force)) return false;
        if (vehicle instanceof ServerPlayer player) {
            player.connection.send(new ClientboundSetPassengersPacket(player));
        }
        return true;
    }

    @Override
    public void removeVehicle() {
        Entity vehicle = getVehicle();
        super.removeVehicle();
        if (vehicle instanceof ServerPlayer player && getVehicle() != player) {
            player.connection.send(new ClientboundSetPassengersPacket(player));
        }
    }

    public boolean doubleJump(Player player) {
        if (!isAlive() || getVehicle() != player || jumped || player.onGround()) return false;
        jumped = true;
        previousWingTicks = wingTicks = 20;
        ((JumpInvoker) player).betweenlands$jump();
        player.fallDistance = -2;
        if (!level().isClientSide) {
            level().broadcastEntityEvent(this, DOUBLE_JUMP);
            level().playSound(null, getX(), getY(), getZ(), SoundRegistry.CHIROMAW_MATRIARCH_FLAP,
                    SoundSource.NEUTRAL, 1, 1);
        }
        return true;
    }

    @Override
    public void handleEntityEvent(byte event) {
        if (event == DOUBLE_JUMP) previousWingTicks = wingTicks = 20;
        else super.handleEntityEvent(event);
    }

    public float wingTicks(float partial) {
        return Mth.lerp(partial, (float) previousWingTicks, wingTicks);
    }

    public float raisedWings(float partial) {
        return Mth.lerp(partial, (float) previousRaisedWings, raisedWings);
    }

    public void setLightning(boolean lightning) {
        entityData.set(VARIANT, lightning ? 1 : 0);
    }

    @Override
    public void tick() {
        super.tick();
        previousWingTicks = wingTicks;
        previousRaisedWings = raisedWings;
        if (wingTicks > 1) wingTicks--;
        if (!isPassenger() || getVehicle().onGround()) {
            jumped = false;
            if (raisedWings > 0) raisedWings--;
            if (raisedWings == 0) wingTicks = 0;
        } else if (raisedWings < 3) {
            raisedWings++;
        }
        if (level().isClientSide) return;
        if (!isPassenger()) {
            if (isInSittingPose()) {
                setDeltaMovement(Vec3.ZERO);
                if (!ceiling(blockPosition())) setOrderedToSit(false);
            } else if (level().getBlockState(blockPosition().below()).isFaceSturdy(level(), blockPosition().below(), Direction.UP)) {
                getMoveControl().setWantedPosition(getX(), getY() + 1, getZ(), 1);
            }
        }
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        var stack = player.getItemInHand(hand);
        if (stack.is(ItemRegistry.SNAIL_FLESH_RAW.get()) && getHealth() < getMaxHealth()) return feed(player, stack, 5);
        if (stack.is(ItemRegistry.NET.get())) return InteractionResult.PASS;
        if (isOwnedBy(player) && hand == InteractionHand.MAIN_HAND) {
            if (!level().isClientSide) perch(player);
            return InteractionResult.sidedSuccess(level().isClientSide);
        }
        return super.mobInteract(player, hand);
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

    private final class AIBarbAttack extends Goal {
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
