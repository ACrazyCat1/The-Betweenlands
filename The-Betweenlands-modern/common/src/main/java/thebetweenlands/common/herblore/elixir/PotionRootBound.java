package thebetweenlands.common.herblore.elixir;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.registries.BlockRegistry;

public class PotionRootBound extends MobEffect {
    public PotionRootBound() {
        super(MobEffectCategory.HARMFUL, 5926017);
        addAttributeModifier(Attributes.MOVEMENT_SPEED, BlockRegistry.id("root_bound"), -1, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
    }

    @Override public boolean shouldApplyEffectTickThisTick(int ticks, int strength) { return true; }

    @Override
    public boolean applyEffectTick(LivingEntity entity, int strength) {
        entity.makeStuckInBlock(Blocks.COBWEB.defaultBlockState(), new Vec3(0.25, 0.05, 0.25));
        entity.setDeltaMovement(0, Math.min(0, entity.getDeltaMovement().y), 0);
        return true;
    }
}
