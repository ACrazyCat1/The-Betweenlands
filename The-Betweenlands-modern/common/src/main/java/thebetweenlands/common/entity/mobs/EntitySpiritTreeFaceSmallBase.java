package thebetweenlands.common.entity.mobs;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.ai.EntityAIHurtByTargetImproved;

public abstract class EntitySpiritTreeFaceSmallBase extends EntitySpiritTreeFace {
    protected EntitySpiritTreeFaceSmallBase(EntityType<? extends EntitySpiritTreeFaceSmallBase> type, Level level) {
        super(type, level);
        if (!level.isClientSide) entityData.set(VARIANT, random.nextInt(2));
    }

    @Override
    protected void registerGoals() {
        targetSelector.addGoal(0, new EntityAIHurtByTargetImproved(this, true));
        targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, false));
        goalSelector.addGoal(0, new AITrackTarget(28));
        goalSelector.addGoal(1, new AIAttackMelee());
        goalSelector.addGoal(2, new AISpit(3, 50, 170));
    }
}
