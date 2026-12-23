package thebetweenlands.common.entity.mobs;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.entity.ai.EntityAIFollowTarget;
import thebetweenlands.common.entity.ai.EntityAIJumpRandomly;
import thebetweenlands.common.registries.BlockRegistry;

public class EntitySporeling extends EntityModelMob {
    private boolean smallJump;

    public EntitySporeling(EntityType<? extends EntitySporeling> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.49);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(3, new EntityAIFollowTarget(this,
                new EntityAIFollowTarget.FollowClosest<>(this, Player.class, 16), 1, 0.5F, 16, false) {
            @Override
            public boolean canUse() {
                return EntitySporeling.this.getFirstPassenger() != null && BuiltInRegistries.ENTITY_TYPE
                        .getKey(EntitySporeling.this.getFirstPassenger().getType()).equals(BlockRegistry.id("splodeshroom"))
                        && super.canUse();
            }
        });
        var closest = new EntityAIFollowTarget.FollowClosest<>(this, EntityRootSprite.class, 10);
        goalSelector.addGoal(4, new EntityAIFollowTarget(this, closest, 0.65, 0.5F, 10, false));
        goalSelector.addGoal(5, new EntityAIJumpRandomly(this, 10,
                () -> !level().getEntitiesOfClass(EntityRootSprite.class, getBoundingBox().inflate(1)).isEmpty()) {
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
