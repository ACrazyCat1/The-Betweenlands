package thebetweenlands.common.block.plant;

import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public final class NettleBlock extends BetweenlandsPlantBlock {
    private final boolean flowered;
    private final Supplier<Block> otherForm;

    public NettleBlock(Properties properties, boolean flowered, Supplier<Block> otherForm) {
        super(properties, PLANT_SOIL);
        this.flowered = flowered;
        this.otherForm = otherForm;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!state.canSurvive(level, pos)) {
            level.removeBlock(pos, false);
            return;
        }
        if (flowered && random.nextInt(350) == 0) {
            BlockPos target = pos.offset(random.nextInt(3) - 1,
                    random.nextInt(2) - random.nextInt(2), random.nextInt(3) - 1);
            if (level.hasChunkAt(target) && level.isEmptyBlock(target) && state.canSurvive(level, target)) {
                level.setBlockAndUpdate(target, otherForm.get().defaultBlockState());
            }
        }
        if (random.nextInt(flowered ? 220 : 240) == 0) {
            level.setBlockAndUpdate(pos, otherForm.get().defaultBlockState());
        }
    }

    @Override
    protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
        if (!level.isClientSide && entity instanceof LivingEntity) {
            entity.hurt(level.damageSources().cactus(), 1.0F);
        }
    }
}
