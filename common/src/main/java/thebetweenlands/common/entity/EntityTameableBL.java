package thebetweenlands.common.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.ai.EntityAINearestAttackableTargetNonCreature;
import thebetweenlands.common.item.LegacyItem;
import thebetweenlands.common.registries.ItemRegistry;

public abstract class EntityTameableBL extends TamableAnimal {
    protected static final EntityDataAccessor<Integer> VARIANT =
            SynchedEntityData.defineId(EntityTameableBL.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<CompoundTag> ANIMATION =
            SynchedEntityData.defineId(EntityTameableBL.class, EntityDataSerializers.COMPOUND_TAG);

    protected EntityTameableBL(EntityType<? extends EntityTameableBL> type, Level level) {
        super(type, level);
        setPersistenceRequired();
    }

    protected void defendOwner(int first, boolean alertOthers) {
        targetSelector.addGoal(first, new OwnerHurtByTargetGoal(this));
        targetSelector.addGoal(first + 1, new OwnerHurtTargetGoal(this));
        var retaliate = new HurtByTargetGoal(this) {
            @Override
            protected void alertOther(Mob ally, LivingEntity attacker) {
                if (ally.getType() == getType()) super.alertOther(ally, attacker);
            }
        };
        targetSelector.addGoal(first + 2, alertOthers ? retaliate.setAlertOthers() : retaliate);
    }

    protected void hostileTargets(int priority, int chance, boolean sight, boolean nearby) {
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
        return entityData.get(VARIANT);
    }

    public CompoundTag animation() {
        var pose = entityData.get(ANIMATION).copy();
        if (isInSittingPose()) pose.putBoolean("Sitting", true);
        return pose;
    }

    protected void pose(String key, boolean active) {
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
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        entityData.set(VARIANT, tag.getInt("Variant"));
        entityData.set(ANIMATION, tag.getCompound("Animation").copy());
    }

    protected static boolean misc(ItemStack stack, int meta) {
        return stack.is(ItemRegistry.ITEMS_MISC.get()) && LegacyItem.metadata(stack) == meta;
    }

    protected InteractionResult feed(Player player, ItemStack stack, float amount) {
        if (!level().isClientSide) {
            heal(amount);
            stack.consume(1, player);
            level().broadcastEntityEvent(this, (byte) 7);
        }
        return InteractionResult.sidedSuccess(level().isClientSide);
    }
}
