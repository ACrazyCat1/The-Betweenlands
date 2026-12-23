package thebetweenlands.common.entity.mobs;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.entity.ai.EntityAIApproachItem;
import thebetweenlands.common.entity.ai.EntityAINearestAttackableTargetNonCreature;
import thebetweenlands.common.entity.ai.EntityAIPeatMummyCharge;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.SoundRegistry;

public class EntityPeatMummy extends EntityModelMob {
    private static final ResourceLocation MUD = BlockRegistry.id("mud");
    private static final ResourceLocation PEAT = BlockRegistry.id("peat");
    private int spawnTicks;
    private int preparation;
    private byte state;
    private boolean carryingStone;

    public EntityPeatMummy(EntityType<? extends EntityPeatMummy> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.2F)
                .add(Attributes.ATTACK_DAMAGE, 6)
                .add(Attributes.FOLLOW_RANGE, 40);
    }

    @Override
    protected void registerGoals() {
        var stone = BuiltInRegistries.ITEM.get(BlockRegistry.id("shimmer_stone"));
        goalSelector.addGoal(1, new EntityAIApproachItem(this, stone, 80, 64, 1.9F, 1.5F) {
            @Override
            protected double getNearSpeed() {
                return isCharging() ? 1 : super.getNearSpeed();
            }

            @Override
            protected double getFarSpeed() {
                return isCharging() ? 1 : super.getFarSpeed();
            }

            @Override
            protected void onPickup() {
                if (isCharging()) stopCharging();
                carryingStone = true;
            }
        });
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1, true));
        goalSelector.addGoal(3, new EntityAIPeatMummyCharge(this));
        targetSelector.addGoal(0, new HurtByTargetGoal(this) {
            @Override
            public boolean canUse() {
                return spawnTicks == 100 && super.canUse();
            }
        });
        targetSelector.addGoal(1, new EntityAINearestAttackableTargetNonCreature<>(this, Player.class, false) {
            @Override
            protected double getFollowDistance() {
                return spawnTicks < 100 ? 8 : super.getFollowDistance();
            }

            @Override
            protected boolean isSuitableTarget(LivingEntity target, boolean invincible) {
                return super.isSuitableTarget(target, invincible)
                        && (spawnTicks < 100 || EntityPeatMummy.this.getSensing().hasLineOfSight(target));
            }
        });
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || isNoAi()) return;
        if (spawnTicks < 100) {
            if (getTarget() != null) {
                if (spawnTicks == 0) playSound(SoundRegistry.PEAT_MUMMY_EMERGE, 1.2F, 1);
                spawnTicks++;
            } else if (spawnTicks > 0) {
                spawnTicks = 100;
            }
            if (!inMud()) spawnTicks = 100;
            setAnimationValue("Spawn", getSpawningProgress());
        }
        if (isPreparing() && ++preparation >= 60) {
            preparation = 0;
            state = 2;
            updateAttributes();
        }
        if (isPreparing() || spawnTicks < 100) {
            getNavigation().stop();
            setDeltaMovement(Vec3.ZERO);
        }
    }

    private boolean inMud() {
        BlockPos center = blockPosition();
        for (BlockPos pos : BlockPos.betweenClosed(center.offset(-1, -2, -1), center.offset(1, -1, 1))) {
            var floor = level().getBlockState(pos);
            var id = BuiltInRegistries.BLOCK.getKey(floor.getBlock());
            if (!id.equals(MUD) && !id.equals(PEAT)
                    && (pos.getY() == center.getY() - 1 || !floor.isSolidRender(level(), pos))) return false;
        }
        return true;
    }

    private void updateAttributes() {
        getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(isCharging() ? 6 * 1.65 : 6);
        getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(isCharging() ? 0.55 : 0.2F);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("spawningTicks", spawnTicks);
        tag.putByte("chargingState", state);
        tag.putInt("chargingPreparation", preparation);
        tag.putBoolean("carryShimmerstone", carryingStone);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        spawnTicks = tag.getInt("spawningTicks");
        state = tag.getByte("chargingState");
        preparation = tag.getInt("chargingPreparation");
        carryingStone = tag.getBoolean("carryShimmerstone");
        updateAttributes();
    }

    public int getMaxChargingCooldown() { return 160; }
    public double getChargingTime() { return 320; }
    public float getSpawningProgress() { return spawnTicks / 100F; }
    public boolean isCharging() { return state == 2; }
    public boolean isPreparing() { return state == 1; }

    public void startCharging() {
        playSound(SoundRegistry.PEAT_MUMMY_CHARGE, 1.75F, (getRandom().nextFloat() * 0.4F + 0.8F) * 0.8F);
        state = 1;
    }

    public void stopCharging() {
        state = 0;
        preparation = 0;
        updateAttributes();
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        if (isCharging()) stopCharging();
        return getSpawningProgress() == 1 && super.doHurtTarget(target);
    }
}
