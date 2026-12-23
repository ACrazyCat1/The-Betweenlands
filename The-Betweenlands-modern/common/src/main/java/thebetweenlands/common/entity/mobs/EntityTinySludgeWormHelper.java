package thebetweenlands.common.entity.mobs;

import java.util.UUID;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class EntityTinySludgeWormHelper extends EntityTinySludgeWorm {
    private UUID owner;

    public EntityTinySludgeWormHelper(EntityType<? extends EntityTinySludgeWormHelper> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.ATTACK_DAMAGE, 3)
                .add(Attributes.FOLLOW_RANGE, 20)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new MeleeAttackGoal(this, 1, false));
        goalSelector.addGoal(1, new RandomStrollGoal(this, 0.8, 1));
        targetSelector.addGoal(0, new HurtByTargetGoal(this));
        targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, LivingEntity.class, 2, true, true, other -> other.getType().getCategory() == MobCategory.MONSTER));
    }

    public void setOwnerId(UUID id) {
        owner = id;
    }

    public Player getOwner() {
        return owner == null ? null : level().getPlayerByUUID(owner);
    }

    @Override
    public boolean canAttack(LivingEntity target) {
        return !(target instanceof EntityTinySludgeWormHelper) && !target.getUUID().equals(owner) && super.canAttack(target);
    }

    @Override
    protected boolean canBeSquashed() {
        return false;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (owner != null) tag.putUUID("OwnerUUID", owner);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        owner = tag.hasUUID("OwnerUUID") ? tag.getUUID("OwnerUUID") : null;
        String legacy = tag.getString("OwnerUUID");
        if (owner == null && !legacy.isEmpty()) {
            try {
                owner = UUID.fromString(legacy);
            } catch (IllegalArgumentException ignored) {
                owner = null;
            }
        }
    }
}
