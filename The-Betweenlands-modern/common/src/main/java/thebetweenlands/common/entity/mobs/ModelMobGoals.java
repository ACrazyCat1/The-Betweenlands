package thebetweenlands.common.entity.mobs;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.capability.PlayerScent;
import thebetweenlands.common.entity.ai.EntityAIAttackOnCollide;
import thebetweenlands.common.entity.ai.EntityAIFlyRandomly;
import thebetweenlands.common.entity.ai.EntityAIFlyingWander;
import thebetweenlands.common.entity.ai.EntityAIFollowTarget;
import thebetweenlands.common.entity.ai.EntityAIHurtByTargetImproved;
import thebetweenlands.common.entity.ai.EntityAIJumpRandomly;
import thebetweenlands.common.entity.ai.EntityAIMoveToDirect;
import thebetweenlands.common.entity.ai.EntityAINearestAttackableSmellyTarget;
import thebetweenlands.common.entity.ai.EntityAINearestAttackableTargetNonCreature;
import thebetweenlands.common.entity.ai.EntityAINearestAttackableTargetNonImmune;
import thebetweenlands.common.entity.ai.EntityAISeekRainShelter;
import thebetweenlands.common.entity.ai.EntityAITargetNonSneaking;
import thebetweenlands.common.entity.ai.EntityAIWightAttack;
import thebetweenlands.common.entity.ai.EntityAIWightBuffSwampHag;
import thebetweenlands.common.entity.ai.EntityAvoidEntityFlatPath;
import thebetweenlands.common.registries.BlockRegistry;

/** Register after construction of the shared body, once the species ID is known. */
final class ModelMobGoals {
    private final EntityModelMob mob;
    private final GoalSelector goals;
    private final GoalSelector targets;
    private DruidGoals druid;
    private LeechGoals leech;
    private CaveFishGoals school;
    private PyradGoals pyrad;
    private PeatMummyGoals mummy;
    private int volatileTicks;
    private boolean volatileForm;
    private int crabCooldown;

    static AttributeSupplier.Builder attributes(String id, double health) {
        var builder = Mob.createMobAttributes().add(Attributes.MAX_HEALTH, health);
        return switch (id) {
            case "root_sprite", "greebling_coracle" -> builder.add(Attributes.MOVEMENT_SPEED, 0.5);
            case "sporeling" -> builder.add(Attributes.MOVEMENT_SPEED, 0.49);
            case "leech" -> builder.add(Attributes.MOVEMENT_SPEED, 0.25).add(Attributes.ATTACK_DAMAGE, 3);
            case "cave_fish" -> builder.add(Attributes.MOVEMENT_SPEED, 0.4).add(Attributes.ATTACK_DAMAGE, 1);
            case "pyrad" -> builder.add(Attributes.MOVEMENT_SPEED, 0.1).add(Attributes.ATTACK_DAMAGE, 6)
                    .add(Attributes.FOLLOW_RANGE, 28);
            case "firefly" -> builder.add(Attributes.MOVEMENT_SPEED, 0.035);
            case "gas_cloud" -> builder.add(Attributes.MOVEMENT_SPEED, 0.065);
            case "chiromaw", "chiromaw_greebling_rider" -> builder.add(Attributes.MOVEMENT_SPEED, 0.095)
                    .add(Attributes.FOLLOW_RANGE, id.equals("chiromaw") ? 20 : 30);
            case "tar_beast" -> builder.add(Attributes.FOLLOW_RANGE, 25);
            case "shambler", "rock_snot" -> builder.add(Attributes.FOLLOW_RANGE, 20);
            case "swarm" -> builder.add(Attributes.FOLLOW_RANGE, 24);
            case "silt_crab", "bubbler_crab" -> builder.add(Attributes.MOVEMENT_SPEED, 0.35)
                    .add(Attributes.ATTACK_DAMAGE, 3);
            case "wight" -> builder.add(Attributes.MOVEMENT_SPEED, 0.33).add(Attributes.ATTACK_DAMAGE, 6)
                    .add(Attributes.FOLLOW_RANGE, 80);
            case "peat_mummy" -> builder.add(Attributes.MOVEMENT_SPEED, 0.2F).add(Attributes.ATTACK_DAMAGE, 6)
                    .add(Attributes.FOLLOW_RANGE, 40);
            case "dark_druid" -> builder.add(Attributes.MOVEMENT_SPEED, 0.45).add(Attributes.ATTACK_DAMAGE, 5)
                    .add(Attributes.KNOCKBACK_RESISTANCE, 0.5);
            default -> builder;
        };
    }

    ModelMobGoals(EntityModelMob mob, String id, GoalSelector goals, GoalSelector targets) {
        this.mob = mob;
        this.goals = goals;
        this.targets = targets;
        switch (id) {
            case "chiromaw_matriarch" -> goals.addGoal(5, new EntityChiromawDroppings.DropGoal(mob));
            case "leech" -> leech = new LeechGoals(mob, goals, targets);
            case "cave_fish" -> school = new CaveFishGoals(mob, goals, targets);
            case "pyrad" -> pyrad = new PyradGoals(mob, goals, targets);
            case "dark_druid" -> druid = new DruidGoals(mob, goals, targets);
            case "peat_mummy" -> mummy = new PeatMummyGoals(mob, goals, targets);
            case "wight" -> wight();
            case "sporeling" -> {
                goals.addGoal(3, new EntityAIFollowTarget(mob,
                        new EntityAIFollowTarget.FollowClosest<>(mob, Player.class, 16), 1, 0.5F, 16, false) {
                    @Override
                    public boolean canUse() {
                        return mob.getFirstPassenger() != null && BuiltInRegistries.ENTITY_TYPE
                                .getKey(mob.getFirstPassenger().getType()).equals(BlockRegistry.id("splodeshroom"))
                                && super.canUse();
                    }
                });
                pair("root_sprite", 4);
            }
            case "root_sprite" -> pair("sporeling", 3);
            case "greebling_coracle" -> goals.addGoal(0, new EntityAvoidEntityFlatPath<>(mob, Player.class, 16, 4, 8));
            case "firefly" -> {
                goals.addGoal(0, new EntityAISeekRainShelter(mob, 0.8));
                goals.addGoal(2, new EntityAIFlyingWander(mob, 0.5));
            }
            case "chiromaw" -> goals.addGoal(2, new EntityAIFlyingWander(mob, 0.5));
            case "chiromaw_greebling_rider" -> {
                goals.addGoal(3, new EntityAIFlyingWander(mob, 0.75, 5));
                targets.addGoal(4, new EntityAINearestAttackableSmellyTarget<>(mob, Player.class, true, PlayerScent::smelly));
            }
            case "gas_cloud" -> gasCloud();
            case "silt_crab", "bubbler_crab" -> crab(id.equals("silt_crab") ? 4 : 5);
            case "lurker" -> targets.addGoal(1, new EntityAINearestAttackableSmellyTarget<>(mob, Player.class, false, PlayerScent::smelly));
            case "swarm" -> targets.addGoal(0, new EntityAINearestAttackableTargetNonImmune<>(mob, Player.class,
                    1, false, false, null, PlayerScent::ignoresInfestation));
            case "wall_lamprey" -> targets.addGoal(0, new EntityAIHurtByTargetImproved(mob, false));
            case "sludge_menace", "wall_living_root" -> targets.addGoal(0, new EntityAIHurtByTargetImproved(mob, true) {
                @Override
                protected double getFollowDistance() {
                    return 8;
                }
            });
            case "rock_snot", "shambler", "spirit_tree_face_large", "spirit_tree_face_small", "tar_beast" ->
                    targets.addGoal(0, new EntityAIHurtByTargetImproved(mob, true));
        }
    }


    private void pair(String partner, int priority) {
        var type = BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id(partner));
        var closest = new EntityAIFollowTarget.FollowClosest<>(mob, EntityModelMob.class,
                other -> other.getType() == type, 10);
        goals.addGoal(priority, new EntityAIFollowTarget(mob, closest, 0.65, 0.5F, 10, false));
        goals.addGoal(priority + 1, new EntityAIJumpRandomly(mob, 10,
                () -> !mob.level().getEntitiesOfClass(EntityModelMob.class, mob.getBoundingBox().inflate(1),
                        other -> other.getType() == type).isEmpty()) {
            @Override
            public void start() {
                mob.smallJump = true;
                super.start();
            }
        });
    }

    private void gasCloud() {
        goals.addGoal(1, new EntityAIFlyRandomly<>(mob) {
            @Override
            protected double getTargetY(RandomSource random, double multiplier) {
                double y = mob.getY();
                if (y <= 0) return y + 16;
                int ground = 0;
                for (int i = 0; i < 6; i++) {
                    var pos = mob.blockPosition().below(i);
                    if (!mob.level().hasChunkAt(pos)) return y;
                    if (!mob.level().isEmptyBlock(pos)) {
                        ground = pos.getY();
                        break;
                    }
                }
                if (y > ground + 6) return y - random.nextFloat() * 32 * multiplier;
                if (random.nextFloat() * 2 - 1 > 0) return y - random.nextFloat() * 2 * (ground + 6 - y) * multiplier;
                return y + (random.nextFloat() * 2 - 1) * 16 * multiplier;
            }

            @Override
            protected double getFlightSpeed() {
                return 0.3;
            }
        });
    }

    private void crab(int priority) {
        goals.addGoal(0, new MeleeAttackGoal(mob, 1, true) {
            @Override public boolean canUse() { return crabCooldown == 0 && super.canUse(); }
            @Override public boolean canContinueToUse() { return crabCooldown == 0 && super.canContinueToUse(); }
        });
        goals.addGoal(1, new AvoidEntityGoal<>(mob, Player.class, 10, 0.7, 0.7) {
            @Override public boolean canUse() { return crabCooldown > 0 && super.canUse(); }
            @Override public boolean canContinueToUse() { return crabCooldown > 0 && super.canContinueToUse(); }
        });
        goals.addGoal(priority, new EntityAIAttackOnCollide(mob));
        targets.addGoal(0, retaliation());
        targets.addGoal(1, new EntityAINearestAttackableTargetNonCreature<>(mob, Player.class, true) {
            @Override public boolean canUse() { return crabCooldown == 0 && super.canUse(); }
            @Override public boolean canContinueToUse() { return crabCooldown == 0 && super.canContinueToUse(); }
        });
    }

    private HurtByTargetGoal retaliation() {
        return new HurtByTargetGoal(mob) {
            @Override
            protected void alertOther(Mob ally, LivingEntity attacker) {
                if (ally.getType() == mob.getType()) super.alertOther(ally, attacker);
            }
        }.setAlertOthers();
    }

    private void wight() {
        targets.addGoal(0, new EntityAITargetNonSneaking(mob, PlayerScent::smelly));
        targets.addGoal(1, retaliation());
        goals.addGoal(1, new EntityAIWightAttack(mob, 1, false, () -> mob.getTarget() == null, () -> volatileForm));
        goals.addGoal(2, new EntityAIWightBuffSwampHag(mob, () -> volatileForm, this::setVolatile,
                () -> mob.level().broadcastEntityEvent(mob, EntityModelMob.VOLATILE_PARTICLES)));
        goals.addGoal(3, new EntityAIMoveToDirect<>(mob, 0.32) {
            @Override
            protected Vec3 getTarget() {
                var target = mob.getTarget();
                return volatileTicks >= 20 && target != null ? target.position().add(0, target.getEyeHeight() / 2, 0) : null;
            }
        });
        goals.addGoal(9, new EntityAIFlyRandomly<>(mob) {
            @Override public boolean canUse() {
                return volatileForm && volatileTicks >= 20 && mob.getTarget() == null && super.canUse();
            }
            @Override protected double getFlightSpeed() { return 0.1; }
        });
    }

    private void setVolatile(boolean active) {
        volatileForm = active;
        volatileTicks = 0;
        mob.setVolatileFlight(active);
    }

    boolean acceptsHit(float damage) {
        return pyrad == null || pyrad.acceptsHit(damage);
    }

    void markSchoolChild() {
        school.markSchoolChild();
    }

    void tick() {
        if (leech != null) leech.tick();
        if (school != null) school.tick();
        if (pyrad != null) pyrad.tick();
        if (druid != null) druid.tick();
        if (mummy != null) mummy.tick();
        if (crabCooldown > 0) crabCooldown--;
        if (volatileForm) {
            if (++volatileTicks < 20) mob.getMoveControl().setWantedPosition(mob.getX(), mob.getY() + 1, mob.getZ(), 0.15);
            mob.noPhysics = volatileTicks >= 20 && volatileTicks <= 600;
            if (volatileTicks > 600) mob.setDeltaMovement(mob.getDeltaMovement().add(0, -0.075, 0));
        }
    }

    void flee() {
        if (crabCooldown == 0) crabCooldown = 200;
    }

    boolean canHit() {
        if (mummy == null) return true;
        if (mummy.isCharging()) mummy.stopCharging();
        return mummy.getSpawningProgress() == 1;
    }

    void save(CompoundTag tag) {
        if (leech != null) leech.save(tag);
        if (school != null) school.save(tag);
        if (pyrad != null) pyrad.save(tag);
        if (druid != null) tag.putInt("Teleport", druid.teleportCooldown);
        if (mummy != null) mummy.save(tag);
        if (volatileForm) {
            tag.putBoolean("volatileState", true);
            tag.putInt("volatileTicks", volatileTicks);
        }
    }

    void load(CompoundTag tag) {
        if (leech != null) leech.load(tag);
        if (school != null) school.load(tag);
        if (pyrad != null) pyrad.load(tag);
        if (druid != null) druid.teleportCooldown = tag.getInt("Teleport");
        if (mummy != null) mummy.load(tag);
        if (mob.species().equals("wight") && tag.getBoolean("volatileState")) {
            setVolatile(true);
            volatileTicks = tag.getInt("volatileTicks");
        }
    }
}
