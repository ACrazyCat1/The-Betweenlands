package thebetweenlands.common.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.Level;

public abstract class EntityAnimalBL extends Animal {
    protected EntityAnimalBL(EntityType<? extends EntityAnimalBL> type, Level level) {
        super(type, level);
        setPersistenceRequired();
    }

    @Override
    public float getWalkTargetValue(net.minecraft.core.BlockPos pos, net.minecraft.world.level.LevelReader level) {
        return 0;
    }
}
