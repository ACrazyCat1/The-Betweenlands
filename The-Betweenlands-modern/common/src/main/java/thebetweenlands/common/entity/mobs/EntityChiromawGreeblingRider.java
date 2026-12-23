package thebetweenlands.common.entity.mobs;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import thebetweenlands.common.capability.PlayerScent;
import thebetweenlands.common.entity.ai.EntityAIFlyingWander;
import thebetweenlands.common.entity.ai.EntityAINearestAttackableSmellyTarget;

public class EntityChiromawGreeblingRider extends EntityChiromaw {
    public EntityChiromawGreeblingRider(EntityType<? extends EntityChiromawGreeblingRider> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.095)
                .add(Attributes.FOLLOW_RANGE, 30);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(3, new EntityAIFlyingWander(this, 0.75, 5));
        targetSelector.addGoal(4, new EntityAINearestAttackableSmellyTarget<>(this, Player.class, true, PlayerScent::smelly));
    }
}
