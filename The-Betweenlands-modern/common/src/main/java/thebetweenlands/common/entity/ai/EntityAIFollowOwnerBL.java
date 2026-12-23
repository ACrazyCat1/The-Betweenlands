package thebetweenlands.common.entity.ai;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;

public class EntityAIFollowOwnerBL extends EntityAIFollowTarget {
    private final TamableAnimal pet;
    private LivingEntity owner;

    public EntityAIFollowOwnerBL(TamableAnimal pet, double speed, float minDist, float maxDist) {
        super(pet, pet::getOwner, speed, minDist, maxDist, true);
        this.pet = pet;
    }

    @Override
    protected LivingEntity getTarget() {
        return owner;
    }

    @Override
    public boolean canUse() {
        owner = pet.getOwner();
        return !pet.isInSittingPose() && super.canUse();
    }

    @Override
    public boolean canContinueToUse() {
        return !pet.isInSittingPose() && super.canContinueToUse();
    }

    @Override
    public void tick() {
        if (!pet.isInSittingPose())
            super.tick();
    }

    @Override
    public void stop() {
        owner = null;
        super.stop();
    }

    @Override
    protected boolean isTeleportFriendlyBlock(BlockPos pos) {
        var level = pet.level();
        BlockPos below = pos.below();
        var floor = level.getBlockState(below);
        return !pet.isPassenger() && floor.isFaceSturdy(level, below, net.minecraft.core.Direction.DOWN)
                && floor.isValidSpawn(level, below, pet.getType()) && level.isEmptyBlock(pos)
                && level.isEmptyBlock(pos.above());
    }
}
