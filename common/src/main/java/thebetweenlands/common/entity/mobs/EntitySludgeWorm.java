package thebetweenlands.common.entity.mobs;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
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
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.registries.BlockRegistry;

public class EntitySludgeWorm extends EntityModelMob {
    protected final List<EntityMultipartDummy> parts = new ArrayList<>();
    private int wallInvulnerabilityTicks = 40;

    public EntitySludgeWorm(EntityType<? extends EntitySludgeWorm> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.21)
                .add(Attributes.ATTACK_DAMAGE, 1.25)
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
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (wallInvulnerabilityTicks > 0) wallInvulnerabilityTicks--;
        if (tickCount < 20 && !onGround()) setDeltaMovement(getDeltaMovement().multiply(1, 0.65, 1));
        Vec3 previous = position();
        float spacing = getSegmentSize();
        for (int i = 0; i < getPartCount() - 1; i++) {
            if (i == parts.size() || parts.get(i).isRemoved()) {
                var part = (EntityMultipartDummy) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("multipart_dummy")).create(level());
                part.setParent(this, spacing, spacing);
                part.setPos(previous);
                if (!level().addFreshEntity(part)) return;
                if (i == parts.size()) parts.add(part);
                else parts.set(i, part);
            }
            var part = parts.get(i);
            Vec3 delta = part.position().subtract(previous);
            if (delta.lengthSqr() < 1E-6) delta = getLookAngle().scale(-1);
            Vec3 next = previous.add(delta.normalize().scale(Math.min(spacing, delta.length())));
            part.setPos(next);
            part.setYRot((float) Math.toDegrees(Math.atan2(delta.x, -delta.z)));
            previous = next;
        }
    }

    protected int getPartCount() {
        return 9;
    }

    protected float getSegmentSize() {
        return 0.3125F;
    }

    @Override
    public boolean hurt(DamageSource source, float damage) {
        if (source.is(DamageTypes.IN_WALL) && wallInvulnerabilityTicks > 0) return false;
        return super.hurt(source, damage);
    }
}
