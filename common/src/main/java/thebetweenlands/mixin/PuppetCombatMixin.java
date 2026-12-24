package thebetweenlands.mixin;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import thebetweenlands.common.capability.recruitment.Puppet;
import thebetweenlands.common.capability.recruitment.Puppeteer;
import thebetweenlands.common.item.ItemRingOfRecruitment;

@Mixin(LivingEntity.class)
public abstract class PuppetCombatMixin {
    @Inject(method = "hurt", at = @At("HEAD"), cancellable = true)
    private void betweenlands$checkAttack(DamageSource source, float amount, CallbackInfoReturnable<Boolean> result) {
        LivingEntity target = (LivingEntity) (Object) this;
        if (target.level().isClientSide) return;
        if (target instanceof ServerPlayer defender && Puppeteer.of(defender).shield().deflect(defender, source)) {
            result.setReturnValue(false);
            return;
        }
        if (target instanceof Mob mob && source.getEntity() instanceof Player player && Puppet.of(mob).belongsTo(player)) {
            result.setReturnValue(false);
            return;
        }
        if (source.getEntity() instanceof Mob attacker && Puppet.of(attacker).bound()) {
            if (source.getDirectEntity() == attacker && attacker.getTarget() != target) {
                result.setReturnValue(false);
                return;
            }
            if (attacker.getRandom().nextInt(4) == 0) target.setLastHurtByMob(attacker);
            Player owner = Puppet.of(attacker).owner();
            if (amount > 1 && owner != null) ItemRingOfRecruitment.pay(owner, 1 + attacker.getRandom().nextInt(2));
        }
    }

    @Inject(method = "hurt", at = @At("RETURN"))
    private void betweenlands$directAttack(DamageSource source, float amount, CallbackInfoReturnable<Boolean> result) {
        if (result.getReturnValueZ() && source.getEntity() instanceof Player player && !player.level().isClientSide
                && !ItemRingOfRecruitment.active(player).isEmpty()) {
            Puppeteer.attack(player, (LivingEntity) (Object) this);
        }
    }

    @Inject(method = "die", at = @At("HEAD"))
    private void betweenlands$refund(DamageSource source, CallbackInfo callback) {
        if ((Object) this instanceof Mob mob && !mob.level().isClientSide) Puppet.of(mob).release();
    }
}
