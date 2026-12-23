package thebetweenlands.common.entity.mobs;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.entity.ai.EntityAIAttackOnCollide;
import thebetweenlands.common.entity.ai.EntityAINearestAttackableTargetNonCreature;

public class EntitySiltCrab extends EntityModelMob {
    private int crabCooldown;

    public EntitySiltCrab(EntityType<? extends EntitySiltCrab> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.35)
                .add(Attributes.ATTACK_DAMAGE, 3);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new MeleeAttackGoal(this, 1, true) {
            @Override public boolean canUse() { return crabCooldown == 0 && super.canUse(); }
            @Override public boolean canContinueToUse() { return crabCooldown == 0 && super.canContinueToUse(); }
        });
        goalSelector.addGoal(1, new AvoidEntityGoal<>(this, Player.class, 10, 0.7, 0.7) {
            @Override public boolean canUse() { return crabCooldown > 0 && super.canUse(); }
            @Override public boolean canContinueToUse() { return crabCooldown > 0 && super.canContinueToUse(); }
        });
        goalSelector.addGoal(collisionPriority(), new EntityAIAttackOnCollide(this));
        targetSelector.addGoal(0, retaliation());
        targetSelector.addGoal(1, new EntityAINearestAttackableTargetNonCreature<>(this, Player.class, true) {
            @Override public boolean canUse() { return crabCooldown == 0 && super.canUse(); }
            @Override public boolean canContinueToUse() { return crabCooldown == 0 && super.canContinueToUse(); }
        });
    }

    private HurtByTargetGoal retaliation() {
        return new HurtByTargetGoal(this) {
            @Override
            protected void alertOther(Mob ally, LivingEntity attacker) {
                if (ally.getType() == EntitySiltCrab.this.getType()) super.alertOther(ally, attacker);
            }
        }.setAlertOthers();
    }

    protected int collisionPriority() {
        return 4;
    }

    @Override
    public void playerTouch(Player player) {
        super.playerTouch(player);
        if (!level().isClientSide && distanceTo(player) <= 1.5F && crabCooldown == 0) crabCooldown = 200;
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide && !isNoAi() && crabCooldown > 0) crabCooldown--;
    }
}
