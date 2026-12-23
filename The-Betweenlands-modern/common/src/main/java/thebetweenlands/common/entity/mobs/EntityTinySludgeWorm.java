package thebetweenlands.common.entity.mobs;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.Difficulty;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LeapAtTargetGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import thebetweenlands.common.herblore.elixir.ElixirEffectRegistry;
import thebetweenlands.common.registries.SoundRegistry;

public class EntityTinySludgeWorm extends EntitySludgeWorm {
    public EntityTinySludgeWorm(EntityType<? extends EntityTinySludgeWorm> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.21)
                .add(Attributes.ATTACK_DAMAGE, 0.5)
                .add(Attributes.FOLLOW_RANGE, 20)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new LeapAtTargetGoal(this, 0.3F));
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1, false));
        goalSelector.addGoal(3, new RandomStrollGoal(this, 0.8, 1));
        targetSelector.addGoal(0, new HurtByTargetGoal(this));
        targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, LivingEntity.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (!canBeSquashed()) return;
        for (Player player : level().getEntitiesOfClass(Player.class, getBoundingBox().inflate(1.5))) {
            if (player.yo <= player.getY() || player.isSpectator()) continue;
            if (getBoundingBox().intersects(player.getBoundingBox())
                    || parts.stream().anyMatch(part -> part.getBoundingBox().intersects(player.getBoundingBox()))) {
                player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 80));
                Difficulty difficulty = level().getDifficulty();
                if (difficulty == Difficulty.NORMAL || difficulty == Difficulty.HARD) {
                    player.addEffect(new MobEffectInstance(BuiltInRegistries.MOB_EFFECT.getHolderOrThrow(
                            ElixirEffectRegistry.EFFECT_DECAY), difficulty == Difficulty.HARD ? 160 : 80, 1));
                }
                lootState().putBoolean("squashed", true);
                playSound(SoundRegistry.WORM_DEATH, 1, 0.5F);
                playSound(SoundRegistry.WORM_SPLAT, 1, 0.5F);
                hurt(damageSources().playerAttack(player), getHealth());
                break;
            }
        }
    }

    @Override
    protected int getPartCount() {
        return 6;
    }

    @Override
    protected float getSegmentSize() {
        return 0.1875F;
    }

    protected boolean canBeSquashed() {
        return true;
    }

    @Override
    public boolean doHurtTarget(Entity victim) {
        return victim.onGround() && hasLineOfSight(victim) && super.doHurtTarget(victim);
    }
}
