package thebetweenlands.common.entity.mobs;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import thebetweenlands.common.capability.PlayerScent;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.entity.ai.EntityAINearestAttackableSmellyTarget;

public class EntityLurker extends EntityModelMob {
    public EntityLurker(EntityType<? extends EntityLurker> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health);
    }

    @Override
    protected void registerGoals() {
        targetSelector.addGoal(1, new EntityAINearestAttackableSmellyTarget<>(this, Player.class, false, PlayerScent::smelly));
    }
}
