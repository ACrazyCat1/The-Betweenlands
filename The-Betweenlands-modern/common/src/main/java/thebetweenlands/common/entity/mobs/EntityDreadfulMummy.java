package thebetweenlands.common.entity.mobs;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.MoveTowardsRestrictionGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.entity.projectiles.EntitySludgeBall;
import thebetweenlands.common.network.clientbound.MobEffectPayload.Effect;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.SoundRegistry;

public class EntityDreadfulMummy extends EntityModelMob {
    private final ServerBossEvent bossInfo = new ServerBossEvent(getDisplayName(),
            BossEvent.BossBarColor.RED, BossEvent.BossBarOverlay.PROGRESS);
    private int spawningState;
    private int untilSpawnMummy;
    private int untilSpawnSludge;
    private int outOfRangeCounter;
    private int outOfRangeCycleCounter;
    private int obstructedCounter;
    private int blockBreakCounter;
    private int spewTicks;
    private boolean spew;
    private LivingEntity currentEatPrey;
    private int eatPreyTimer;

    public EntityDreadfulMummy(EntityType<? extends EntityDreadfulMummy> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.ATTACK_DAMAGE, 8)
                .add(Attributes.FOLLOW_RANGE, 40)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new MeleeAttackGoal(this, 1, false));
        goalSelector.addGoal(2, new MoveTowardsRestrictionGoal(this, 1));
        goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 16));
        goalSelector.addGoal(4, new RandomStrollGoal(this, 1));
        goalSelector.addGoal(5, new RandomLookAroundGoal(this));
        targetSelector.addGoal(0, new HurtByTargetGoal(this).setAlertOthers());
        targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, false));
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        bossInfo.setProgress(getHealth() / getMaxHealth());
        LivingEntity target = getTarget();
        updateRange(target);
        if (blockBreakCounter > 0 && --blockBreakCounter == 0) breakBlocks();
        if (spew) {
            spewTicks++;
            if (target != null && spewTicks > 60 && (spewTicks / 5) % 5 == 0) spewSludge(target);
        } else {
            spewTicks = 0;
        }
        if (spawningState < 180 || spew) {
            if (spawningState == 0) playSound(SoundRegistry.DREADFUL_PEAT_MUMMY_EMERGE, 1.2F, 1);
            if (spew) {
                if (spawningState > 108) spawningState--;
            } else {
                spawningState++;
            }
            setAnimationValue("Spawn", getSpawningProgress());
            if (target != null) lookAt(target, 360, 360);
            if (spawningState < 180) return;
        }
        if (tickCount % 12 == 0 && level().getNearestPlayer(this, 32) == null) heal(1);
        if (target != null) {
            if (untilSpawnMummy <= 0 && level().getEntitiesOfClass(EntityPeatMummy.class, getBoundingBox().inflate(64),
                    mummy -> distanceToSqr(mummy) <= 4096 && mummy.getSpawningProgress() >= 1).size() < 4) spawnMummy();
            if (untilSpawnSludge <= 0) {
                untilSpawnSludge = 150;
                lookAt(target, 360, 360);
                spawnSludge(getLookAngle().multiply(0.5, 1, 0.5), false);
                playSound(SoundRegistry.DREADFUL_PEAT_MUMMY_RETCH, 1, 0.7F + random.nextFloat() * 0.6F);
            }
        }
        if (untilSpawnMummy > 0) untilSpawnMummy--;
        if (untilSpawnSludge > 0) untilSpawnSludge--;
        if (currentEatPrey != null) updateEatPrey();
    }

    @Override
    protected void tickDeath() {
        deathTime++;
        if (!(level() instanceof ServerLevel server)) return;
        bossInfo.setProgress(0);
        if (deathTime == 1) playSound(SoundRegistry.DREADFUL_PEAT_MUMMY_DEATH, 1, 1);
        setDeltaMovement(Vec3.ZERO);
        if (deathTime > 40 && deathTime % 5 == 0) ExperienceOrb.award(server, getBoundingBox().getCenter(), 100);
        if (deathTime == 80) ExperienceOrb.award(server, getBoundingBox().getCenter(), 1200);
        if (deathTime > 120) remove(RemovalReason.KILLED);
    }

    public float getSpawningProgress() {
        return spawningState / 180F;
    }

    @Override
    public void travel(Vec3 movement) {
        super.travel(spawningState < 180 || spew ? Vec3.ZERO : movement);
    }

    private void updateRange(LivingEntity target) {
        if (target != null && (distanceTo(target) > 24 || target.getY() > getBoundingBox().maxY - 0.25)) {
            if (obstructedCounter > 0 && spew) {
                if (++outOfRangeCycleCounter > 200) {
                    outOfRangeCycleCounter = 0;
                    outOfRangeCounter = 0;
                }
            } else {
                outOfRangeCounter += 2;
            }
        } else {
            outOfRangeCounter = Math.max(0, outOfRangeCounter - (target != null && distanceTo(target) < 4 ? 2 : 1));
        }
        if (tickCount % 10 == 0) {
            if (target != null && !hasLineOfSight(target)) obstructedCounter += 2;
            else obstructedCounter = Math.max(0, obstructedCounter - 1);
        }
        if (obstructedCounter == 0) outOfRangeCycleCounter = Math.max(0, outOfRangeCycleCounter - 1);
        if (obstructedCounter > 10 && target != null) {
            obstructedCounter = 0;
            BlockPos pos = target.blockPosition();
            if (!level().isEmptyBlock(pos.below()) && level().getEntitiesOfClass(EntityMummyArm.class, new AABB(pos)).isEmpty()) {
                var arm = (EntityMummyArm) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("mummy_arm")).create(level());
                if (arm != null) {
                    arm.setPos(Vec3.atBottomCenterOf(pos));
                    level().addFreshEntity(arm);
                }
            }
            blockBreakCounter = 40;
        }
        if (outOfRangeCounter > 300) {
            outOfRangeCounter = 300;
            spew = true;
        } else if (outOfRangeCounter == 0) {
            spew = false;
        }
        setAnimationFlag("Spew", spew);
    }

    private void breakBlocks() {
        if (!level().getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING)) return;
        AABB area = getBoundingBox().expandTowards(getLookAngle().multiply(1.5, 0, 1.5));
        for (BlockPos pos : BlockPos.betweenClosed(BlockPos.containing(area.minX, area.minY, area.minZ), BlockPos.containing(area.maxX, area.maxY, area.maxZ))) {
            BlockState state = level().getBlockState(pos);
            float hardness = state.getDestroySpeed(level(), pos);
            if (!state.isAir() && !state.hasBlockEntity() && hardness >= 0 && hardness <= 2.5F) {
                level().destroyBlock(pos, true, this);
            }
        }
    }

    private void spawnMummy() {
        var mummy = (EntityPeatMummy) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("peat_mummy")).create(level());
        if (mummy == null) return;
        mummy.setPos(getX() + random.nextInt(6) - 3, getY(), getZ() + random.nextInt(6) - 3);
        if (!level().noCollision(mummy) || !level().isUnobstructed(mummy)) return;
        untilSpawnMummy = 350;
        mummy.setTarget(getTarget());
        mummy.setHealth(30);
        mummy.lootState().putBoolean("bossMummy", true);
        if (level().addFreshEntity(mummy)) Effect.MUMMY_SUMMON.send(mummy);
        playSound(SoundRegistry.DREADFUL_PEAT_MUMMY_SCREAM, 1, 1);
    }

    private void spawnSludge(Vec3 velocity, boolean ranged) {
        var ball = (EntitySludgeBall) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("sludge_ball")).create(level());
        if (ball == null) return;
        ball.setOwner(this);
        ball.setBreakBlocks(ranged);
        double direction = Math.toRadians(yBodyRot);
        double offset = ranged ? 0.75 : 3.5;
        ball.setPos(getX() - Math.sin(direction) * offset, getY() + (ranged ? 0.3 : getBbHeight()),
                getZ() + Math.cos(direction) * offset);
        ball.setDeltaMovement(velocity);
        level().addFreshEntity(ball);
    }

    private void spewSludge(LivingEntity target) {
        int numBalls = 1 + random.nextInt(3);
        for (int i = 1; i < numBalls; i++) {
            double vy = 0.5 + random.nextFloat() * 1.3;
            double apexTime = vy / 0.03;
            double fall = target.getY() - getY() - vy * apexTime / 2;
            if (fall >= 0) continue;
            double time = apexTime + Math.sqrt(-2 * fall / 0.03);
            Vec3 delta = target.position().subtract(position()).add(target.getDeltaMovement().scale(time / 3))
                    .add(random.nextFloat() * 2 - 1, 0, random.nextFloat() * 2 - 1).multiply(1, 0, 1);
            spawnSludge(delta.normalize().scale(Math.min(delta.length() / time * 3, 1.5)).add(0, vy, 0), true);
        }
        if (spewTicks % 5 == 0) {
            playSound(SoundRegistry.DREADFUL_PEAT_MUMMY_RETCH, 1, 0.7F + random.nextFloat() * 0.6F);
            playSound(SoundRegistry.DREADFUL_PEAT_MUMMY_LICK, 1, 1);
        }
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        if (getSpawningProgress() < 0.95F && !spew || !isAlive()) return false;
        if (!super.doHurtTarget(target)) return false;
        if (random.nextInt(6) == 0 && target instanceof LivingEntity prey && prey != currentEatPrey
                && !(prey instanceof Player player && player.isCreative()) && !spew) {
            currentEatPrey = prey;
            eatPreyTimer = 60;
            setAnimationFlag("Eating", true);
        }
        playSound(SoundRegistry.DREADFUL_PEAT_MUMMY_SWIPE, 1, 0.7F + random.nextFloat() * 0.6F);
        return true;
    }

    private void updateEatPrey() {
        if (!currentEatPrey.isAlive() || currentEatPrey.level() != level() || eatPreyTimer-- <= 0) {
            currentEatPrey = null;
            setAnimationFlag("Eating", false);
            return;
        }
        double direction = Math.toRadians(yBodyRot);
        currentEatPrey.teleportTo(getX() - Math.sin(direction) * 1.7, getY() + 0.25, getZ() + Math.cos(direction) * 1.7);
        currentEatPrey.setYRot(yBodyRot + 180);
        currentEatPrey.fallDistance = 0;
        if (tickCount % 10 == 0) {
            currentEatPrey.hurt(damageSources().mobAttack(this), 3);
            playSound(SoundRegistry.DREADFUL_PEAT_MUMMY_BITE, 1, 1);
            playSound(SoundRegistry.DREADFUL_PEAT_MUMMY_LICK, 1, 1);
        }
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return super.hurt(source, amount);
        if (source.is(DamageTypes.FALL) || source.is(DamageTypes.FALLING_BLOCK) || source.is(DamageTypes.IN_WALL)
                || source.is(DamageTypes.CRAMMING) || source.is(DamageTypes.DROWN) || source.is(DamageTypes.HOT_FLOOR)
                || source.is(DamageTypes.IN_FIRE) || source.is(DamageTypes.ON_FIRE)
                || currentEatPrey != null && source.getEntity() == currentEatPrey || getSpawningProgress() < 0.95F && !spew) return false;
        if (!super.hurt(source, spew ? amount * 0.25F : amount)) return false;
        if (source.getEntity() != null && blockBreakCounter == 0) blockBreakCounter = 20;
        return true;
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        bossInfo.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        bossInfo.removePlayer(player);
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return false;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("deathTicks", deathTime);
        tag.putInt("spawningState", spawningState);
        tag.putInt("untilSpawnMummy", untilSpawnMummy);
        tag.putInt("untilSpawnSludge", untilSpawnSludge);
        tag.putInt("outOfRangeCounter", outOfRangeCounter);
        tag.putBoolean("spew", spew);
        tag.putInt("spewTicks", spewTicks);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("deathTicks")) deathTime = tag.getInt("deathTicks");
        if (tag.contains("spawningState")) spawningState = tag.getInt("spawningState");
        if (tag.contains("untilSpawnMummy")) untilSpawnMummy = tag.getInt("untilSpawnMummy");
        if (tag.contains("untilSpawnSludge")) untilSpawnSludge = tag.getInt("untilSpawnSludge");
        if (tag.contains("outOfRangeCounter")) outOfRangeCounter = tag.getInt("outOfRangeCounter");
        if (tag.contains("spew")) spew = tag.getBoolean("spew");
        if (tag.contains("spewTicks")) spewTicks = tag.getInt("spewTicks");
    }
}
