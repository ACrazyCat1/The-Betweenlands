package thebetweenlands.common.entity.mobs;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.entity.EntityVisuals;
import thebetweenlands.common.entity.ai.EntityAIFlyRandomly;
import thebetweenlands.common.entity.movement.FlightMoveHelper;

public class EntityGasCloud extends EntityModelMob {
    public EntityGasCloud(EntityType<? extends EntityGasCloud> type, Level level) {
        super(type, level);
        setNoGravity(true);
        navigation = new FlyingPathNavigation(this, level);
        moveControl = new FlightMoveHelper(this) {
            @Override
            protected boolean isNotColliding(Vec3 direction, double distance) {
                var level = mob.level();
                for (int i = 1; i < distance; i++) {
                    BlockPos pos = BlockPos.containing(mob.position().add(direction.scale(i)));
                    if (!level.hasChunkAt(pos)) return false;
                    var state = level.getBlockState(pos);
                    if (!state.getFluidState().isEmpty() || mob.getTarget() == null && state.isSolidRender(level, pos)) {
                        return false;
                    }
                }
                return true;
            }
        };
        noPhysics = true;
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.065);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new EntityAIFlyRandomly<>(this) {
            @Override
            protected double getTargetY(RandomSource random, double multiplier) {
                double y = EntityGasCloud.this.getY();
                if (y <= 0) return y + 16;
                int ground = 0;
                for (int i = 0; i < 6; i++) {
                    var pos = EntityGasCloud.this.blockPosition().below(i);
                    if (!EntityGasCloud.this.level().hasChunkAt(pos)) return y;
                    if (!EntityGasCloud.this.level().isEmptyBlock(pos)) {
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

    @Override
    public void tick() {
        super.tick();
        EntityVisuals.tick("gas_cloud", this);
    }
}
