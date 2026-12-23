package thebetweenlands.common.entity.mobs;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.UUID;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelObject;
import thebetweenlands.common.registries.BlockRegistry;

public final class EntityVolatileSoul extends EntityModelObject {
    private final ArrayDeque<Vec3> trail;

    private UUID owner;
    private int strikes;
    private LivingEntity target;

    public EntityVolatileSoul(EntityType<? extends EntityVolatileSoul> type, Level level) {
        super(type, level, "volatile_soul");
        trail = level.isClientSide ? new ArrayDeque<>(4) : null;
    }

    public Collection<Vec3> trail() {
        return trail == null ? java.util.List.of() : trail;
    }

    public static void spawn(EntityWight wight) {
        Level level = wight.level();
        if (level.getEntitiesOfClass(EntityVolatileSoul.class, wight.getBoundingBox().inflate(16)).size() >= 16) return;
        var soul = (EntityVolatileSoul) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("volatile_soul")).create(level);
        soul.owner = wight.getUUID();
        Vec3 direction = new Vec3(level.random.nextFloat() - 0.5F, level.random.nextFloat() / 2,
                level.random.nextFloat() - 0.5F).normalize();
        soul.setPos(wight.position().add(direction.multiply(0.5, 1.5, 0.5)));
        soul.setDeltaMovement(direction.add(soul.random.nextGaussian() * 0.0075, soul.random.nextGaussian() * 0.0075,
                soul.random.nextGaussian() * 0.0075));
        level.addFreshEntity(soul);
    }

    @Override
    public void tick() {
        super.tick();
        if (trail != null) {
            if (trail.size() == 4) trail.removeLast();
            trail.addFirst(position());
        }
        if (level() instanceof ServerLevel server) {
            if (server.getDifficulty() == Difficulty.PEACEFUL || owner == null
                    || !(server.getEntity(owner) instanceof EntityWight wight) || !wight.isAlive() || !wight.isVolatile()) {
                discard();
                return;
            }
            if (target == null || !target.isAlive()) {
                var nearby = level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(16),
                        candidate -> candidate.isAlive() && candidate.getType() != wight.getType());
                var players = random.nextInt(4) > 0 ? nearby.stream().filter(Player.class::isInstance).toList() : null;
                var eligible = players == null || players.isEmpty() ? nearby : players;
                target = eligible.isEmpty() ? null : eligible.get(random.nextInt(eligible.size()));
            }
            if (tickCount >= 10) {
                if (target != null) {
                    Vec3 direction = target.getBoundingBox().getCenter().subtract(position()).normalize();
                    Vec3 velocity = getDeltaMovement().add(direction.scale(0.075));
                    setDeltaMovement(velocity.lengthSqr() > 0.64 ? velocity.normalize().scale(0.8) : velocity);
                }
                var block = level().clip(new ClipContext(position(), position().add(getDeltaMovement()),
                        ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
                var hit = ProjectileUtil.getEntityHitResult(level(), this, position(), block.getLocation(),
                        getBoundingBox().expandTowards(getDeltaMovement()).inflate(2), entity -> entity.isPickable());
                if (hit != null && hit.getEntity() instanceof LivingEntity victim
                        && victim.getType() != wight.getType() && !(victim instanceof EntitySwampHag)) {
                    if (victim instanceof Player player && player.isBlocking() && player.getUseItemRemainingTicks() <= 15) {
                        strikes++;
                        setDeltaMovement(getDeltaMovement().scale(-6));
                    } else {
                        victim.hurt(damageSources().indirectMagic(this, wight), 3);
                        discard();
                        return;
                    }
                } else if (hit != null || block.getType() != HitResult.Type.MISS) {
                    setDeltaMovement(Vec3.ZERO);
                }
            }
        }
        move(MoverType.SELF, getDeltaMovement());
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (isInvulnerableTo(source)) return false;
        if (!level().isClientSide) {
            if (++strikes >= 3) {
                discard();
                return true;
            }
            if (source.getEntity() == null) return false;
            setDeltaMovement(source.getEntity().getLookAngle().scale(1.5));
            hurtMarked = true;
        }
        return true;
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.hasUUID("ownerUUID")) owner = tag.getUUID("ownerUUID");
        strikes = tag.getInt("strikes");
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (owner != null) tag.putUUID("ownerUUID", owner);
        tag.putInt("strikes", strikes);
    }
}
