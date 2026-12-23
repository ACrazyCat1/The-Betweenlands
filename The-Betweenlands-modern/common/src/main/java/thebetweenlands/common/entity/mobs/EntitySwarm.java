package thebetweenlands.common.entity.mobs;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import thebetweenlands.common.capability.PlayerScent;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.entity.ai.EntityAINearestAttackableTargetNonImmune;

public class EntitySwarm extends EntityModelMob {
    public EntitySwarm(EntityType<? extends EntitySwarm> type, Level level) {
        super(type, level);
        setNoGravity(true);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.FOLLOW_RANGE, 24);
    }

    @Override
    protected void registerGoals() {
        targetSelector.addGoal(0, new EntityAINearestAttackableTargetNonImmune<>(this, Player.class,
                            1, false, false, null, PlayerScent::ignoresInfestation));
    }
}
