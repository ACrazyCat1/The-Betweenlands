package thebetweenlands.common.entity.ai;

import java.util.EnumSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.goal.Goal;

public class EntityAISitBL extends Goal {
    private final TamableAnimal pet;

    public EntityAISitBL(TamableAnimal pet) {
        this.pet = pet;
        setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP));
    }

    @Override
    public boolean canUse() {
        if (!pet.isTame() || pet.isInWater())
            return false;
        if (!pet.onGround()
                && !BuiltInRegistries.ENTITY_TYPE.getKey(pet.getType())
                        .toString()
                        .equals("thebetweenlands:chiromaw_tame"))
            return false;
        LivingEntity owner = pet.getOwner();
        return owner == null
                || ((pet.distanceToSqr(owner) >= 144 || owner.getLastHurtByMob() == null) && pet.isOrderedToSit());
    }

    @Override
    public void start() {
        pet.getNavigation().stop();
        pet.setInSittingPose(true);
    }

    @Override
    public void stop() {
        pet.setInSittingPose(false);
    }

    public void setSitting(boolean sitting) {
        pet.setOrderedToSit(sitting);
    }
}
