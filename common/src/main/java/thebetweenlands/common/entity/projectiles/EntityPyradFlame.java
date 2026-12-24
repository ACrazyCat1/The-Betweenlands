package thebetweenlands.common.entity.projectiles;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.projectile.SmallFireball;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityVisuals;
import thebetweenlands.common.registries.BlockRegistry;

public final class EntityPyradFlame extends SmallFireball {
    public EntityPyradFlame(EntityType<? extends EntityPyradFlame> type, Level level) {
        super(type, level);
    }

    public static void fire(Mob shooter, Vec3 direction) {
        var flame = (EntityPyradFlame) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("pyrad_flame")).create(shooter.level());
        flame.setOwner(shooter);
        flame.setPos(shooter.getX(), shooter.getY(0.5) + 0.5, shooter.getZ());
        flame.setDeltaMovement(direction.normalize().scale(0.1));
        shooter.level().addFreshEntity(flame);
    }

    @Override
    public void tick() {
        super.tick();
        clearFire();
        if (!level().isClientSide && tickCount >= 1200) discard();
        if (level().isClientSide) EntityVisuals.tick("pyrad_flame", this);
    }
}
