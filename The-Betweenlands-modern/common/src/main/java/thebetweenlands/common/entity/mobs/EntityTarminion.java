package thebetweenlands.common.entity.mobs;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.EntityTameableBL;
import thebetweenlands.common.entity.ai.EntityAIFollowOwnerBL;

public class EntityTarminion extends EntityTameableBL {
    private int despawnTicks;

    public EntityTarminion(EntityType<? extends EntityTarminion> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.5)
                .add(Attributes.ATTACK_DAMAGE, 4)
                .add(Attributes.FOLLOW_RANGE, 32);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new MeleeAttackGoal(this, 1, true));
        goalSelector.addGoal(2, new EntityAIFollowOwnerBL(this, 1, 3, 40));
        goalSelector.addGoal(3, new RandomStrollGoal(this, 0.5));
        hostileTargets(3, 10, false, false);
        defendOwner(0, false);
    }

    @Override
    public boolean fireImmune() {
        return true;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("despawnTicks", despawnTicks);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        despawnTicks = tag.getInt("despawnTicks");
    }
    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide) return;
        if (++despawnTicks > 7200) hurt(damageSources().generic(), getMaxHealth());
    }
}
