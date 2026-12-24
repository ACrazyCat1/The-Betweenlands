package thebetweenlands.common.entity.ai;

import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public final class EntityAISeekRainShelter extends Goal {
    private final PathfinderMob creature;
    private final double speed;
    private Vec3 shelter;

    public EntityAISeekRainShelter(PathfinderMob creature, double speed) {
        this.creature = creature;
        this.speed = speed;
        setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        var level = creature.level();
        BlockPos pos = BlockPos.containing(creature.getX(), creature.getBoundingBox().minY, creature.getZ());
        if (!level.isRainingAt(pos) && !level.isRainingAt(pos.above())) {
            return false;
        }
        var random = creature.getRandom();
        for (int i = 0; i < 10; ++i) {
            BlockPos candidate = pos.offset(random.nextInt(20) - 10, random.nextInt(6) - 3, random.nextInt(20) - 10);
            if (!level.isRainingAt(candidate) && level.isEmptyBlock(candidate)) {
                shelter = Vec3.atCenterOf(candidate);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean canContinueToUse() {
        return !creature.getNavigation().isDone();
    }

    @Override
    public void start() {
        creature.getNavigation().moveTo(shelter.x, shelter.y, shelter.z, speed);
    }
}
