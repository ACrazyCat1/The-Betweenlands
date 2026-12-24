package thebetweenlands.common.entity.ai;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.phys.Vec3;

public class EntityAIAttackOnCollide extends Goal {
    protected final Mob attacker;
    protected int attackTick;
    protected boolean useStandardAttack;

    public EntityAIAttackOnCollide(Mob mob) {
        this(mob, false);
    }

    public EntityAIAttackOnCollide(Mob mob, boolean standard) {
        attacker = mob;
        useStandardAttack = standard;
    }

    @Override
    public boolean canUse() {
        return attacker.getTarget() != null && attacker.getTarget().isAlive();
    }

    @Override
    public boolean canContinueToUse() {
        return canUse();
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        LivingEntity target = attacker.getTarget();
        if (target == null)
            return;
        attacker.getLookControl().setLookAt(target, 30, 30);
        attackTick = Math.max(attackTick - 1, 0);
        attackEntity(target, attacker.distanceToSqr(target.getX(), target.getBoundingBox().minY, target.getZ()));
    }

    protected void attackEntity(LivingEntity target, double distanceSquared) {
        if (distanceSquared <= getAttackReachSqr(target) && attackTick <= 0) {
            attackTick = 20;
            attacker.swing(InteractionHand.MAIN_HAND);
            if (useStandardAttack)
                useStandardAttack(attacker, target);
            else
                attacker.doHurtTarget(target);
        }
    }

    protected double getAttackReachSqr(LivingEntity target) {
        float reach = attacker.getBbWidth() * 2;
        return reach * reach + target.getBbWidth();
    }

    public static boolean useStandardAttack(Mob mob, Entity target) {
        return useStandardAttack(mob, target, true, null);
    }

    public static boolean useStandardAttack(Mob mob, Entity target, DamageSource source) {
        return useStandardAttack(mob, target, true, source);
    }

    public static boolean useStandardAttack(Mob mob, Entity target, boolean knockback) {
        return useStandardAttack(mob, target, knockback, null);
    }

    public static boolean useStandardAttack(Mob mob, Entity target, boolean knockback, DamageSource source) {
        float damage = mob.getAttribute(Attributes.ATTACK_DAMAGE) == null
                ? 2
                : (float) mob.getAttributeValue(Attributes.ATTACK_DAMAGE);
        return useStandardAttack(mob, target, damage, knockback, source);
    }

    public static boolean useStandardAttack(Mob mob, Entity target, float damage, boolean knockback) {
        return useStandardAttack(mob, target, damage, knockback, null);
    }

    public static boolean useStandardAttack(
            Mob mob, Entity target, float damage, boolean knockback, DamageSource source) {
        if (!(mob.level() instanceof ServerLevel level))
            return false;
        if (source == null)
            source = mob.damageSources().mobAttack(mob);
        ItemStack weapon = mob.getMainHandItem();
        float bonus = 0;
        if (target instanceof LivingEntity) {
            damage = EnchantmentHelper.modifyDamage(level, weapon, target, source, damage);
            bonus = EnchantmentHelper.modifyKnockback(level, weapon, target, source, 0);
        }
        Vec3 motion = target.getDeltaMovement();
        boolean hit = target.hurt(source, damage);
        if (!knockback)
            target.setDeltaMovement(motion);
        if (!hit)
            return false;
        if (knockback && bonus > 0 && target instanceof LivingEntity victim) {
            double yaw = Math.toRadians(mob.getYRot());
            victim.knockback(bonus * 0.5, Math.sin(yaw), -Math.cos(yaw));
            mob.setDeltaMovement(mob.getDeltaMovement().multiply(0.6, 1, 0.6));
        }
        EnchantmentHelper.doPostAttackEffects(level, target, source);
        if (target instanceof Player player && weapon.getItem() instanceof AxeItem
                && player.getUseItem().is(Items.SHIELD)) {
            int efficiency = EnchantmentHelper.getItemEnchantmentLevel(
                    level.registryAccess()
                            .lookupOrThrow(net.minecraft.core.registries.Registries.ENCHANTMENT)
                            .getOrThrow(Enchantments.EFFICIENCY),
                    weapon);
            if (level.random.nextFloat() < 0.25F + efficiency * 0.05F) {
                player.getCooldowns().addCooldown(Items.SHIELD, 100);
                level.broadcastEntityEvent(player, (byte) 30);
            }
        }
        return true;
    }
}
