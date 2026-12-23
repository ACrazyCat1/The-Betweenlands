package thebetweenlands.common.entity.mobs;

import java.util.UUID;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.entity.EntityVisuals;

public class EntityFlameJet extends EntityModelMob {
    private UUID shooter;

    public EntityFlameJet(EntityType<? extends EntityFlameJet> type, Level level) {
        super(type, level);
        setNoGravity(true);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health);
    }

    @Override
    public void tick() {
        super.tick();
        EntityVisuals.tick("flame_jet", this);
        if (!(level() instanceof ServerLevel server)) return;
        if (tickCount > 20) {
            discard();
            return;
        }
        var owner = shooter == null ? null : server.getEntity(shooter);
        for (var victim : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox())) {
            if (victim instanceof EntityFlameJet || victim == owner) continue;
            if (!victim.fireImmune()) {
                if (victim.hurt(damageSources().onFire(), 5)) victim.igniteForSeconds(5);
            } else if (owner instanceof Mob mob) {
                victim.hurt(damageSources().mobAttack(mob), 2);
            }
            discard();
            break;
        }
    }

    @Override
    public boolean fireImmune() {
        return true;
    }
    public void setShooter(LivingEntity entity) {
        shooter = entity.getUUID();
    }

    @Override
    public boolean hurt(DamageSource source, float damage) {
        return false;
    }
}
