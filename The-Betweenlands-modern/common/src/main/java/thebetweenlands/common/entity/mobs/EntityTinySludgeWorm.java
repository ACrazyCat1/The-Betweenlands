package thebetweenlands.common.entity.mobs;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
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
            var bounds = player.getBoundingBox().inflate(1.0E-7);
            if (getBoundingBox().intersects(bounds) || parts.stream().anyMatch(part -> part.getBoundingBox().intersects(bounds))) {
                player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 80));
                Difficulty difficulty = level().getDifficulty();
                if (difficulty == Difficulty.NORMAL || difficulty == Difficulty.HARD) {
                    player.addEffect(new MobEffectInstance(BuiltInRegistries.MOB_EFFECT.getHolderOrThrow(
                            ElixirEffectRegistry.EFFECT_DECAY), difficulty == Difficulty.HARD ? 160 : 80, 1));
                }
                lootState().putBoolean("squashed", true);
                level().broadcastEntityEvent(this, EVENT_SQUASHED);
                playSound(SoundRegistry.WORM_DEATH, 1, 0.5F);
                playSound(SoundRegistry.WORM_SPLAT, 1, 0.5F);
                hurt(damageSources().playerAttack(player), getHealth());
                break;
            }
        }
    }

    public static final byte EVENT_SQUASHED = 80;

    public boolean isSquashed() {
        return lootState().getBoolean("squashed");
    }

    @Override
    protected void tickDeath() {
        if (isSquashed()) deathTime = 19;
        super.tickDeath();
    }

    @Override
    public void handleEntityEvent(byte event) {
        if (event != EVENT_SQUASHED) {
            super.handleEntityEvent(event);
            return;
        }
        var particle = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.MUD.defaultBlockState());
        for (int i = 0; i < 100; i++) {
            Vec3 offset = new Vec3(random.nextFloat() - 0.5, random.nextFloat() - 0.5, random.nextFloat() - 0.5);
            Vec3 velocity = offset.normalize().scale(0.4);
            level().addParticle(particle, getX() + offset.x + 0.1, getY() + offset.y + 0.1, getZ() + offset.z + 0.1,
                    velocity.x, velocity.y, velocity.z);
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
