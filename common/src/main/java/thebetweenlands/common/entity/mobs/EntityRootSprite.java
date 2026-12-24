package thebetweenlands.common.entity.mobs;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.entity.ai.EntityAIFollowTarget;
import thebetweenlands.common.entity.ai.EntityAIJumpRandomly;

public class EntityRootSprite extends EntityModelMob {
    private boolean smallJump;

    public EntityRootSprite(EntityType<? extends EntityRootSprite> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.5);
    }

    @Override
    protected void registerGoals() {
        var closest = new EntityAIFollowTarget.FollowClosest<>(this, EntitySporeling.class, 10);
        goalSelector.addGoal(3, new EntityAIFollowTarget(this, closest, 0.65, 0.5F, 10, false));
        goalSelector.addGoal(4, new EntityAIJumpRandomly(this, 10,
                () -> !level().getEntitiesOfClass(EntitySporeling.class, getBoundingBox().inflate(1)).isEmpty()) {
            @Override
            public void start() {
                smallJump = true;
                super.start();
            }
        });
    }

    @Override
    protected float getJumpPower() {
        if (!smallJump) return super.getJumpPower();
        smallJump = false;
        return 0.2F;
    }
}
