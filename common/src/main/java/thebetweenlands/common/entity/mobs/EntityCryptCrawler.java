package thebetweenlands.common.entity.mobs;

import java.util.EnumSet;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.registries.ItemRegistry;

public class EntityCryptCrawler extends EntityModelMob {
    private boolean chief, blocking;
    private int chargeCooldown;
    private float standing;

    public EntityCryptCrawler(EntityType<? extends EntityCryptCrawler> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.31)
                .add(Attributes.ATTACK_DAMAGE, 1.75)
                .add(Attributes.FOLLOW_RANGE, 20)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.25);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new FloatGoal(this));
        goalSelector.addGoal(2, new AIShieldCharge());
        goalSelector.addGoal(3, new AIShieldBlock());
        goalSelector.addGoal(4, new MeleeAttackGoal(this, 1, true));
        goalSelector.addGoal(5, new RandomStrollGoal(this, 1));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(0, new NearestAttackableTargetGoal<>(this, Player.class, 3, true, true, null).setUnseenMemoryTicks(120));
        targetSelector.addGoal(3, new HurtByTargetGoal(this).setAlertOthers());
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (chargeCooldown > 0) chargeCooldown--;
        standing = Mth.clamp(standing + (variant() == 0 && getTarget() != null && distanceToSqr(getTarget()) <= 9 ? 0.1F : -0.1F), 0, 1);
        setAnimationValue("Standing", standing);
        setAnimationFlag("Blocking", blocking);
        setAnimationFlag("LeftHand", isLeftHanded());
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason, SpawnGroupData group) {
        if (random.nextInt(3) == 0) {
            chief = random.nextInt(3) == 0;
            setAnimationFlag("Chief", chief);
            entityData.set(VARIANT, 1);
            setLeftHanded(random.nextFloat() < 0.05F);
            setRandomEquipment();
            getAttribute(Attributes.MAX_HEALTH).setBaseValue(chief ? 100 : 30);
            getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(chief ? 4.25 : 2.5);
            getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(chief ? 0.28 : 0.29);
            getAttribute(Attributes.KNOCKBACK_RESISTANCE).setBaseValue(chief ? 0.75 : 0.5);
            setHealth(getMaxHealth());
        }
        return super.finalizeSpawn(level, difficulty, reason, group);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        super.onSyncedDataUpdated(key);
        if (VARIANT.equals(key) || ANIMATION.equals(key)) refreshDimensions();
    }

    @Override
    public EntityDimensions getDefaultDimensions(Pose pose) {
        if (animation().getBoolean("Chief")) return EntityDimensions.scalable(level().isClientSide ? 1.2F : 0.98F, 1.9F);
        if (variant() == 1) return EntityDimensions.scalable(0.75F, 1.5F);
        float angle = level().isClientSide ? animation().getFloat("Standing") : 0;
        return EntityDimensions.scalable(0.95F - angle * 0.2F, 1 + angle * 0.75F);
    }

    private void setRandomEquipment() {
        Item weapon = chief ? ItemRegistry.OCTINE_SWORD.get() : switch (random.nextInt(5)) {
            case 0 -> ItemRegistry.WIGHTS_BANE.get();
            case 1 -> ItemRegistry.WEEDWOOD_SWORD.get();
            case 2 -> ItemRegistry.BONE_SWORD.get();
            case 3 -> ItemRegistry.BONE_AXE.get();
            default -> ItemRegistry.WEEDWOOD_AXE.get();
        };
        setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(weapon));
        int shield = chief ? 0 : random.nextInt(3);
        if (shield < 2) setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(chief ? ItemRegistry.SYRMORITE_SHIELD.get()
                : shield == 0 ? ItemRegistry.WEEDWOOD_SHIELD.get() : ItemRegistry.BONE_SHIELD.get()));
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        Vec3 pos = source.getSourcePosition();
        if (blocking && !getOffhandItem().isEmpty() && pos != null && pos.subtract(position()).dot(getLookAngle()) > 0) {
            getOffhandItem().hurtAndBreak(1, this, EquipmentSlot.OFFHAND);
            return false;
        }
        return super.hurt(source, amount);
    }

    private class AIShieldCharge extends Goal {
        private int chargeTimer;
        AIShieldCharge() { setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK)); }
        @Override public boolean canUse() {
            return chief && getTarget() != null && !getOffhandItem().isEmpty() && chargeCooldown == 0;
        }
        @Override public void start() { chargeTimer = 0; blocking = true; }
        @Override public boolean canContinueToUse() { return canUse() && chargeTimer < 60; }
        @Override public boolean requiresUpdateEveryTick() { return true; }
        @Override public void tick() {
            var target = getTarget();
            if (target == null) return;
            if (++chargeTimer < 20) lookAt(target, 30, 30);
            else {
                getNavigation().moveTo(target, 1.5);
                if (distanceToSqr(target) < 4) {
                    doHurtTarget(target);
                    target.push(getLookAngle().x, 0.3, getLookAngle().z);
                    chargeTimer = 60;
                }
            }
        }
        @Override public void stop() {
            chargeCooldown = 80 + random.nextInt(90);
            blocking = false;
            getNavigation().stop();
        }
    }

    private class AIShieldBlock extends Goal {
        private int delay, duration;
        AIShieldBlock() { setFlags(EnumSet.of(Flag.LOOK)); }
        @Override public boolean canUse() {
            return getTarget() != null && !getOffhandItem().isEmpty() && --delay <= 0;
        }
        @Override public void start() { blocking = true; duration = 40 + random.nextInt(40); }
        @Override public boolean canContinueToUse() { return getTarget() != null && --duration > 0 && !getOffhandItem().isEmpty(); }
        @Override public boolean requiresUpdateEveryTick() { return true; }
        @Override public void tick() { if (getTarget() != null) lookAt(getTarget(), 30, 30); }
        @Override public void stop() { blocking = false; delay = 4 + random.nextInt(5); }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("is_chief", chief);
        tag.putInt("chargeCooldown", chargeCooldown);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("is_chief")) chief = tag.getBoolean("is_chief");
        setAnimationFlag("Chief", chief);
        if (chief) entityData.set(VARIANT, 1);
        if (tag.contains("chargeCooldown")) chargeCooldown = tag.getInt("chargeCooldown");
    }
}
