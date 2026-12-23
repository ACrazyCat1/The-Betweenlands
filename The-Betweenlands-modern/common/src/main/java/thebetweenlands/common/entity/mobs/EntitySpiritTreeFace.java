package thebetweenlands.common.entity.mobs;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.projectiles.EntitySapSpit;
import thebetweenlands.common.registries.BlockRegistry;

public abstract class EntitySpiritTreeFace extends EntityMovingWallFace {
    private int spitTicks;
    private float spitDamage;

    protected EntitySpiritTreeFace(EntityType<? extends EntitySpiritTreeFace> type, Level level) {
        super(type, level);
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (spitTicks > 0 && ++spitTicks > 6) {
            spitTicks = 0;
            var target = getTarget();
            if (target == null) return;
            var spit = (EntitySapSpit) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("sap_spit")).create(level());
            spit.setOwner(this);
            spit.setDamage(spitDamage);
            spit.setPos(getEyePosition().add(getLookAngle().scale(getBbWidth() * 0.5)));
            Vec3 delta = target.getBoundingBox().getCenter().subtract(spit.position());
            spit.shoot(delta.x, delta.y + delta.horizontalDistance() * 0.2, delta.z, 1, 1);
            level().addFreshEntity(spit);
        }
        setAnimationValue("SpitTicks", spitTicks);
    }

    @Override
    protected boolean isValidBlockForMovement(BlockPos pos, BlockState state) {
        return BuiltInRegistries.BLOCK.getKey(state.getBlock()).equals(BlockRegistry.id("log_spirit_tree"));
    }

    protected class AIAttackMelee extends Goal {
        @Override
        public boolean canUse() {
            return getTarget() != null && distanceToSqr(getTarget()) < 4 && tickCount % 20 == 0;
        }

        @Override
        public void start() {
            doHurtTarget(getTarget());
        }
    }

    protected class AISpit extends Goal {
        private final float damage;
        private final int minCooldown, maxCooldown;
        private int cooldown;

        protected AISpit(float damage, int min, int max) {
            this.damage = damage;
            minCooldown = min;
            maxCooldown = max;
            cooldown = min + random.nextInt(max - min);
        }

        @Override
        public boolean canUse() {
            return getTarget() != null && hasLineOfSight(getTarget()) && --cooldown <= 0;
        }

        @Override
        public void start() {
            cooldown = minCooldown + random.nextInt(maxCooldown - minCooldown);
            spitDamage = damage;
            spitTicks = 1;
        }
    }
}
