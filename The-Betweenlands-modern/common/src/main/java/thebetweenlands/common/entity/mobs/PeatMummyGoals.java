package thebetweenlands.common.entity.mobs;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.ai.EntityAIApproachItem;
import thebetweenlands.common.entity.ai.EntityAINearestAttackableTargetNonCreature;
import thebetweenlands.common.entity.ai.EntityAIPeatMummyCharge;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.SoundRegistry;

final class PeatMummyGoals implements EntityAIPeatMummyCharge.ChargeState {
    private static final ResourceLocation MUD = BlockRegistry.id("mud");
    private static final ResourceLocation PEAT = BlockRegistry.id("peat");
    private final EntityModelMob mob;
    private int spawnTicks;
    private int preparation;
    private byte state;
    private boolean carryingStone;

    PeatMummyGoals(EntityModelMob mob, GoalSelector goals, GoalSelector targets) {
        this.mob = mob;
        var stone = BuiltInRegistries.ITEM.get(BlockRegistry.id("shimmer_stone"));
        goals.addGoal(1, new EntityAIApproachItem(mob, stone, 80, 64, 1.9F, 1.5F) {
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
        goals.addGoal(2, new MeleeAttackGoal(mob, 1, true));
        goals.addGoal(3, new EntityAIPeatMummyCharge(mob, this));
        targets.addGoal(0, new HurtByTargetGoal(mob) {
            @Override
            public boolean canUse() {
                return spawnTicks == 100 && super.canUse();
            }
        });
        targets.addGoal(1, new EntityAINearestAttackableTargetNonCreature<>(mob, Player.class, false) {
            @Override
            protected double getFollowDistance() {
                return spawnTicks < 100 ? 8 : super.getFollowDistance();
            }

            @Override
            protected boolean isSuitableTarget(LivingEntity target, boolean invincible) {
                return super.isSuitableTarget(target, invincible)
                        && (spawnTicks < 100 || mob.getSensing().hasLineOfSight(target));
            }
        });
    }

    void tick() {
        if (spawnTicks < 100) {
            if (mob.getTarget() != null) {
                if (spawnTicks == 0) mob.playSound(SoundRegistry.PEAT_MUMMY_EMERGE, 1.2F, 1);
                spawnTicks++;
            } else if (spawnTicks > 0) {
                spawnTicks = 100;
            }
            if (!inMud()) spawnTicks = 100;
            mob.setAnimationValue("Spawn", getSpawningProgress());
        }
        if (isPreparing() && ++preparation >= 60) {
            preparation = 0;
            state = 2;
            updateAttributes();
        }
        if (isPreparing() || spawnTicks < 100) {
            mob.getNavigation().stop();
            mob.setDeltaMovement(Vec3.ZERO);
        }
    }

    private boolean inMud() {
        BlockPos center = mob.blockPosition();
        for (BlockPos pos : BlockPos.betweenClosed(center.offset(-1, -2, -1), center.offset(1, -1, 1))) {
            var floor = mob.level().getBlockState(pos);
            var id = BuiltInRegistries.BLOCK.getKey(floor.getBlock());
            if (!id.equals(MUD) && !id.equals(PEAT)
                    && (pos.getY() == center.getY() - 1 || !floor.isSolidRender(mob.level(), pos))) return false;
        }
        return true;
    }

    private void updateAttributes() {
        mob.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(isCharging() ? 6 * 1.65 : 6);
        mob.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(isCharging() ? 0.55 : 0.2F);
    }

    void save(CompoundTag tag) {
        tag.putInt("spawningTicks", spawnTicks);
        tag.putByte("chargingState", state);
        tag.putInt("chargingPreparation", preparation);
        tag.putBoolean("carryShimmerstone", carryingStone);
    }

    void load(CompoundTag tag) {
        spawnTicks = tag.getInt("spawningTicks");
        state = tag.getByte("chargingState");
        preparation = tag.getInt("chargingPreparation");
        carryingStone = tag.getBoolean("carryShimmerstone");
        updateAttributes();
    }

    @Override public int getMaxChargingCooldown() { return 160; }
    @Override public double getChargingTime() { return 320; }
    @Override public float getSpawningProgress() { return spawnTicks / 100F; }
    @Override public boolean isCharging() { return state == 2; }
    @Override public boolean isPreparing() { return state == 1; }

    @Override
    public void startCharging() {
        mob.playSound(SoundRegistry.PEAT_MUMMY_CHARGE, 1.75F, (mob.getRandom().nextFloat() * 0.4F + 0.8F) * 0.8F);
        state = 1;
    }

    @Override
    public void stopCharging() {
        state = 0;
        preparation = 0;
        updateAttributes();
    }
}
