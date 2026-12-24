package thebetweenlands.common.entity.mobs;

import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.navigation.WallClimberNavigation;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.EntityModelMob;

public abstract class EntityClimberBase extends EntityModelMob {
    protected boolean dropping;
    protected Direction attachedSide = Direction.DOWN;

    protected EntityClimberBase(EntityType<? extends EntityClimberBase> type, Level level) {
        super(type, level);
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        return new WallClimberNavigation(this, level);
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (isNoAi()) return;
        Direction next = Direction.DOWN;
        if (!dropping && !onGround() && !isInWater()) {
            BlockPos ceiling = BlockPos.containing(getX(), getBoundingBox().maxY + 0.25, getZ());
            if (level().getBlockState(ceiling).isFaceSturdy(level(), ceiling, Direction.DOWN)) {
                next = Direction.UP;
            } else {
                for (var side : Direction.Plane.HORIZONTAL) {
                    var pos = blockPosition().relative(side);
                    if (level().getBlockState(pos).isFaceSturdy(level(), pos, side.getOpposite())) {
                        next = side;
                        break;
                    }
                }
            }
        }
        attachedSide = next;
        setNoGravity(next == Direction.UP);
        if (next != Direction.DOWN) {
            fallDistance = 0;
            if (next == Direction.UP) setDeltaMovement(getDeltaMovement().multiply(1, 0, 1));
            else if (horizontalCollision) setDeltaMovement(getDeltaMovement().add(0, 0.2, 0));
        }
        setAnimationValue("AttachedSide", next.get3DDataValue());
    }

    @Override
    public boolean onClimbable() {
        return !dropping && (horizontalCollision || attachedSide != Direction.DOWN);
    }
}
