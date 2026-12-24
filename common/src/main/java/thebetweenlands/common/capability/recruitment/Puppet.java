package thebetweenlands.common.capability.recruitment;

import java.util.EnumSet;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import thebetweenlands.common.entity.ai.EntityAIAttackOnCollide;
import thebetweenlands.common.entity.ai.EntityAIFollowTarget;
import thebetweenlands.common.entity.ai.EntityAINearestAttackableTargetNonCreature;
import thebetweenlands.common.entity.ai.puppet.EntityAIGoTo;
import thebetweenlands.common.entity.ai.puppet.EntityAIGuardHome;
import thebetweenlands.common.entity.ai.puppet.EntityAIPuppet;
import thebetweenlands.common.entity.ai.puppet.EntityAIStay;
import thebetweenlands.common.capability.equipment.EquipmentInventory;
import thebetweenlands.common.item.ItemRingOfRecruitment;

public final class Puppet {
    public interface Holder {
        Puppet betweenlands$puppet();
    }

    private final Mob mob;
    private final GoalSelector movement;
    private final GoalSelector targets;
    private UUID ownerId;
    private UUID ringId;
    private Player owner;
    private int ticks;
    private int cost;
    private BlockPos home;
    private boolean staying;
    private EntityAIStay stay;
    private EntityAIGoTo goTo;

    public Puppet(Mob mob, GoalSelector movement, GoalSelector targets) {
        this.mob = mob;
        this.movement = movement;
        this.targets = targets;
    }

    public static Puppet of(Mob mob) {
        return ((Holder) mob).betweenlands$puppet();
    }

    public boolean bound() {
        return ownerId != null;
    }

    public boolean belongsTo(Player player) {
        return player != null && player.getUUID().equals(ownerId);
    }

    public Player owner() {
        if (!bound()) return null;
        if (owner == null || !owner.isAlive() || owner.level() != mob.level()) {
            Player candidate = mob.level().getPlayerByUUID(ownerId);
            owner = candidate != null && candidate.getBoundingBox().intersects(mob.getBoundingBox().inflate(24))
                    ? candidate : null;
        }
        return owner;
    }

    public boolean canSummon(Player player) {
        return !staying && home == null || player.distanceToSqr(mob) < 36;
    }

    private void sync() {
        CompoundTag tag = new CompoundTag();
        if (bound()) {
            tag.putUUID("puppeteer", ownerId);
            tag.putBoolean("stay", staying);
            tag.putBoolean("guard", home != null);
        }
        RecruitmentData.of(mob).betweenlands$recruitment(tag);
    }

    public void bind(Player player, UUID ring, int price) {
        owner = player;
        ownerId = player.getUUID();
        ringId = ring;
        cost = price;
        ticks = Integer.MAX_VALUE;
        sync();
        install();
    }

    public void release() {
        if (!bound()) return;
        var ring = ItemRingOfRecruitment.active(owner());
        if (!ring.isEmpty() && ringId.equals(ItemRingOfRecruitment.identity(ring))) {
            ring.setDamageValue(Math.max(0, ring.getDamageValue() - cost));
            EquipmentInventory.of(owner).publish();
        }
        ownerId = ringId = null;
        owner = null;
        ticks = cost = 0;
        home = null;
        staying = false;
        mob.setTarget(null);
        mob.setLastHurtByMob(null);
        EntityAIPuppet.removePuppetAI(movement);
        EntityAIPuppet.removePuppetAI(targets);
        stay = null;
        goTo = null;
        sync();
    }

    public void cycle(Player player) {
        if (home != null) {
            home = null;
            staying = true;
        } else if (staying) {
            staying = false;
        } else {
            home = mob.blockPosition();
        }
        if (stay != null) stay.setStay(staying);
        sync();
        if (staying) mob.setTarget(null);
        String mode = staying ? "stay" : home != null ? "guard" : "follow";
        player.displayClientMessage(Component.translatable("chat.ring_of_recruitment.state." + mode,
                mob.getDisplayName()), true);
    }

    public void moveTo(BlockPos pos) {
        if (goTo == null) return;
        goTo.setTarget(pos);
        mob.setTarget(null);
    }

    public void tick() {
        if (!bound()) return;
        Player player = owner();
        var ring = ItemRingOfRecruitment.active(player);
        if (--ticks <= 0 || player != null && (ring.isEmpty() || !ringId.equals(ItemRingOfRecruitment.identity(ring)))) {
            release();
            return;
        }
        if (stay == null) install();
        if (staying) mob.setTarget(null);
        if (player != null && mob.getHealth() < mob.getMaxHealth() - 0.1F && mob.tickCount % 40 == 0
                && (!staying && home == null || player.distanceToSqr(mob) < 36)
                && ItemRingOfRecruitment.pay(player, 3) == 3) {
            mob.heal(2);
            ((ServerLevel) mob.level()).sendParticles(ParticleTypes.HEART, mob.getX(), mob.getEyeY() + 0.25,
                    mob.getZ(), 1, 0, 0, 0, 0);
        }
    }

    private static Player controller(LivingEntity living) {
        return living instanceof Mob other ? of(other).owner() : null;
    }

    private void install() {
        mob.setPersistenceRequired();
        mob.setTarget(null);
        mob.setLastHurtByMob(null);
        var actions = EntityAIPuppet.addPuppetAI(this::owner, mob, movement, Puppet::controller);
        actions.addGoal(0, new FloatGoal(mob));
        stay = new EntityAIStay(mob);
        stay.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
        stay.setStay(staying);
        actions.addGoal(1, stay);
        var follow = new EntityAIFollowTarget(mob, this::owner, 1.2, 10, 2, true) {
            @Override
            public boolean canUse() {
                return home == null && super.canUse();
            }
            @Override
            public boolean canContinueToUse() {
                return home == null && super.canContinueToUse();
            }
        };
        follow.setFlags(EnumSet.of(Goal.Flag.MOVE));
        actions.addGoal(3, follow);
        goTo = new EntityAIGoTo(mob, 1.2) {
            @Override
            public boolean canUse() {
                return home == null && super.canUse();
            }
            @Override
            public boolean canContinueToUse() {
                return home == null && super.canContinueToUse();
            }
        };
        goTo.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
        actions.addGoal(4, goTo);
        Goal attack;
        if (mob instanceof PathfinderMob creature) {
            var selection = EntityAIPuppet.addPuppetAI(this::owner, mob, targets, Puppet::controller);
            selection.addGoal(0, new EntityAINearestAttackableTargetNonCreature<>(mob, Mob.class, 0, true, true,
                    candidate -> candidate.getType().getCategory() == MobCategory.MONSTER && !of(candidate).bound()
                            && !(candidate instanceof OwnableEntity pet && pet.getOwnerUUID() != null)) {
                @Override
                protected double getFollowDistance() {
                    return 16;
                }
                @Override
                public boolean canUse() {
                    return home != null && super.canUse();
                }
            });
            actions.addGoal(2, new EntityAIGuardHome(creature, 1, 24, () -> home));
            attack = new MeleeAttackGoal(creature, 1.2, true) {
                @Override
                protected void checkAndPerformAttack(LivingEntity enemy) {
                    float reach = mob.getBbWidth() * 2;
                    if (isTimeToAttack() && mob.distanceToSqr(enemy) <= reach * reach + enemy.getBbWidth()) {
                        resetAttackCooldown();
                        mob.swing(InteractionHand.MAIN_HAND);
                        if (mob.getAttribute(Attributes.ATTACK_DAMAGE) == null || !mob.doHurtTarget(enemy)) {
                            EntityAIAttackOnCollide.useStandardAttack(mob, enemy);
                        }
                    }
                }
            };
            actions.addGoal(6, new RandomStrollGoal(creature, 1));
        } else {
            attack = new EntityAIAttackOnCollide(mob, true);
        }
        attack.setFlags(EnumSet.of(Goal.Flag.LOOK));
        actions.addGoal(5, attack);
    }

    public void save(CompoundTag parent) {
        if (!bound()) return;
        var tag = new CompoundTag();
        tag.putUUID("puppeteer", ownerId);
        tag.putUUID("ring", ringId);
        tag.putInt("recruitmentCost", cost);
        tag.putInt("ticks", ticks);
        tag.putBoolean("stay", staying);
        if (home != null) tag.putLong("guardHome", home.asLong());
        parent.put("thebetweenlands:puppet", tag);
    }

    public void load(CompoundTag parent) {
        var tag = parent.getCompound("thebetweenlands:puppet");
        if (!tag.hasUUID("puppeteer") || !tag.hasUUID("ring")) return;
        ownerId = tag.getUUID("puppeteer");
        ringId = tag.getUUID("ring");
        cost = tag.getInt("recruitmentCost");
        ticks = tag.getInt("ticks");
        staying = tag.getBoolean("stay");
        home = tag.contains("guardHome") ? BlockPos.of(tag.getLong("guardHome")) : null;
        sync();
    }
}
