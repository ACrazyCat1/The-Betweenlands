package thebetweenlands.common.block.plant;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.VineBlock;
import net.minecraft.world.level.block.state.BlockState;

public final class HazardousVineBlock extends VineBlock {
    private final boolean poisonous;

    public HazardousVineBlock(Properties properties, boolean poisonous) {
        super(properties);
        this.poisonous = poisonous;
    }

    public boolean isPoisonous() {
        return poisonous;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Level level = context.getLevel();
        BlockPos above = context.getClickedPos().above();
        BlockState ceiling = level.getBlockState(above);
        if (!ceiling.isAir() && !ceiling.is(this) && !ceiling.isFaceSturdy(level, above, Direction.UP)) {
            return null;
        }
        return super.getStateForPlacement(context);
    }

    @Override
    protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
        if (!level.isClientSide && entity instanceof LivingEntity living) {
            if (!poisonous) {
                living.hurt(level.damageSources().cactus(), 1.0F);
            } else if (level.random.nextInt(200) == 0) {
                living.addEffect(new MobEffectInstance(MobEffects.POISON, 50, 25));
            }
        }
    }
}
