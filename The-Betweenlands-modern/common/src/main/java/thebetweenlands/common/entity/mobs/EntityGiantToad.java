package thebetweenlands.common.entity.mobs;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityTameableBL;

public class EntityGiantToad extends EntityTameableBL {
    private int temper;
    private int groundTicks;
    private int strokeTicks;

    public EntityGiantToad(EntityType<? extends EntityGiantToad> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.05)
                .add(Attributes.ATTACK_DAMAGE, 4);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new PanicGoal(this, 1));
        goalSelector.addGoal(2, new RandomStrollGoal(this, 1));
        goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 6));
        goalSelector.addGoal(4, new RandomLookAroundGoal(this));
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("Temper", temper);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        temper = tag.getInt("Temper");
    }
    @Override
    public void tick() {
        super.tick();
        groundTicks = onGround() ? groundTicks + 1 : 0;
        if (strokeTicks > 0) strokeTicks--;
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        var stack = player.getItemInHand(hand);
        return feedToad(player, stack);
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

    @Override
    public LivingEntity getControllingPassenger() {
        return getFirstPassenger() instanceof Player rider ? rider : null;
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
}
