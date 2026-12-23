package thebetweenlands.common.entity.mobs;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import thebetweenlands.common.registries.BlockRegistry;

public class EntityLargeSludgeWorm extends EntitySludgeWorm {
    private int eggSacMovementCooldown;
    private float eggSacPercentage = -1;

    public EntityLargeSludgeWorm(EntityType<? extends EntityLargeSludgeWorm> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.19)
                .add(Attributes.ATTACK_DAMAGE, 6)
                .add(Attributes.FOLLOW_RANGE, 20)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new MeleeAttackGoal(this, 1, false));
        goalSelector.addGoal(3, new RandomStrollGoal(this, 0.8, 1));
        targetSelector.addGoal(0, new HurtByTargetGoal(this));
        targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, LivingEntity.class, 10, true, false, other -> other.getType().getCategory() != MobCategory.MONSTER && !(other instanceof EntitySludgeWorm)));
        goalSelector.addGoal(4, new AILayEggSac());
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (eggSacMovementCooldown > 0) eggSacMovementCooldown--;
        else if (eggSacPercentage >= 0) {
            eggSacPercentage += 0.005F;
            if (eggSacPercentage >= 1 && !parts.isEmpty()) {
                var egg = BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("tiny_worm_egg_sac")).create(level());
                egg.setPos(parts.getLast().position());
                if (level().addFreshEntity(egg)) eggSacPercentage = -1;
            }
            setAnimationValue("EggSac", eggSacPercentage);
        }
    }

    @Override
    protected int getPartCount() {
        return 5;
    }

    @Override
    protected float getSegmentSize() {
        return 0.8F;
    }

    @Override
    public boolean hurt(DamageSource source, float damage) {
        if (!level().isClientSide && source.getEntity() != null && random.nextInt(6) == 0 && damage > 0.5 && !parts.isEmpty()) {
            var sludge = (EntitySmollSludge) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("smoll_sludge")).create(level());
            sludge.setPos(parts.get(random.nextInt(parts.size())).position());
            level().addFreshEntity(sludge);
        }
        return super.hurt(source, damage);
    }

    private class AILayEggSac extends Goal {
        private int cooldown = 30;

        @Override
        public boolean canUse() {
            if (getTarget() == null || eggSacPercentage >= 0 || cooldown-- > 0) return false;
            var area = getBoundingBox().inflate(16);
            var type = BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("tiny_worm_egg_sac"));
            boolean available = level().getEntities(EntityLargeSludgeWorm.this, area, entity -> entity.getType() == type).size() < 5
                    && level().getEntitiesOfClass(EntityTinySludgeWorm.class, area).size() < 8;
            cooldown = available ? 30 + random.nextInt(30) : 10 + random.nextInt(20);
            return available;
        }

        @Override
        public void start() {
            eggSacPercentage = 0.00001F;
            eggSacMovementCooldown = 50;
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("eggSacCooldown", eggSacMovementCooldown);
        tag.putFloat("eggSacPercentage", eggSacPercentage);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("eggSacCooldown")) eggSacMovementCooldown = tag.getInt("eggSacCooldown");
        if (tag.contains("eggSacPercentage")) eggSacPercentage = tag.getFloat("eggSacPercentage");
    }
}
