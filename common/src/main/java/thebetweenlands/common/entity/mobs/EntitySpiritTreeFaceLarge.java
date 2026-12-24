package thebetweenlands.common.entity.mobs;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.ai.EntityAIHurtByTargetImproved;

public class EntitySpiritTreeFaceLarge extends EntitySpiritTreeFace {
    public EntitySpiritTreeFaceLarge(EntityType<? extends EntitySpiritTreeFaceLarge> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.15)
                .add(Attributes.ATTACK_DAMAGE, 12)
                .add(Attributes.FOLLOW_RANGE, 48);
    }

    @Override
    protected void registerGoals() {
        targetSelector.addGoal(0, new EntityAIHurtByTargetImproved(this, true));
        targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, false));
        goalSelector.addGoal(0, new AITrackTarget(48));
        goalSelector.addGoal(1, new AIAttackMelee());
        goalSelector.addGoal(2, new AISpit(4.5F, 50, 170));
    }
}
