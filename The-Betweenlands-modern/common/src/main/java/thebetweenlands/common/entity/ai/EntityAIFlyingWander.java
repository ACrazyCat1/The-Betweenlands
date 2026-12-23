package thebetweenlands.common.entity.ai;

import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;

public class EntityAIFlyingWander extends Goal {
    protected final PathfinderMob entity;
    protected final double speed;
    protected int executionChance;
    protected boolean mustUpdate;
    private Vec3 destination;

    public EntityAIFlyingWander(PathfinderMob entity, double speed) {
        this(entity, speed, 10);
    }

    public EntityAIFlyingWander(PathfinderMob entity, double speed, int chance) {
        this.entity = entity;
        this.speed = speed;
        executionChance = chance;
        setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        if (!mustUpdate && entity.getRandom().nextInt(executionChance) != 0)
            return false;
        destination = getPosition();
        if (destination == null)
            return false;
        if (destination.y - groundHeight(BlockPos.containing(destination)) >= 8)
            destination = destination.add(0, -6, 0);
        mustUpdate = false;
        return true;
    }

    private int groundHeight(BlockPos pos) {
        var level = entity.level();
        if (level.canSeeSky(pos))
            return level.getHeight(Heightmap.Types.MOTION_BLOCKING, pos.getX(), pos.getZ());
        for (int i = 0; i < 8; i++)
            if (!level.isEmptyBlock(pos.below(i)))
                return pos.getY() - i;
        return 0;
    }

    protected Vec3 getPosition() {
        return DefaultRandomPos.getPos(entity, 15, 4);
    }

    @Override
    public boolean canContinueToUse() {
        return !entity.getNavigation().isDone() && !entity.getMoveControl().hasWanted();
    }

    @Override
    public void start() {
        if (!entity.getMoveControl().hasWanted())
            entity.getNavigation().moveTo(destination.x, destination.y, destination.z, speed);
    }

    public void makeUpdate() {
        mustUpdate = true;
    }
}
