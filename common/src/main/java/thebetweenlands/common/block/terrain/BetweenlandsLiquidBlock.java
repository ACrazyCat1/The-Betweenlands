package thebetweenlands.common.block.terrain;

import java.util.function.Supplier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;
import thebetweenlands.common.capability.decay.DecayStats;
import thebetweenlands.common.herblore.elixir.ElixirEffectRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FlowingFluid;
import thebetweenlands.common.capability.PlayerScent;
import thebetweenlands.common.fluid.BetweenlandsLiquid;
import thebetweenlands.common.registries.WorldgenRegistry;
import thebetweenlands.platform.PlatformLiquidBlock;

public final class BetweenlandsLiquidBlock extends PlatformLiquidBlock {
    private final BetweenlandsLiquid liquid;

    public BetweenlandsLiquidBlock(BetweenlandsLiquid liquid, Supplier<? extends FlowingFluid> source) {
        super(source, liquid.blockProperties());
        this.liquid = liquid;
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean moved) {
        if (liquid != BetweenlandsLiquid.TAR || !solidifyTar(level, pos)) super.onPlace(state, level, pos, oldState, moved);
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block neighbor,
                                   BlockPos neighborPos, boolean moved) {
        if (liquid != BetweenlandsLiquid.TAR || !solidifyTar(level, pos)) super.neighborChanged(state, level, pos, neighbor, neighborPos, moved);
    }

    @Override
    protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
        if (liquid == BetweenlandsLiquid.STAGNANT_WATER && !level.isClientSide && entity instanceof Player player) {
            var decay = BuiltInRegistries.MOB_EFFECT.getHolderOrThrow(ElixirEffectRegistry.EFFECT_DECAY);
            if (!player.hasEffect(decay)) player.addEffect(new MobEffectInstance(decay, 60, 3));
            DecayStats.of(player).addDecayAcceleration(0.1F);
            PlayerScent.of(player).expose(level.getGameTime());
        }
        if (liquid.isWater()) return;
        int depth = state.getValue(LEVEL);
        double surface = pos.getY() + 1 - ((depth >= 8 ? 0 : depth) + 1) / 9.0F;
        if (liquid == BetweenlandsLiquid.TAR && entity instanceof LivingEntity
                && !(entity instanceof Player player && player.isCreative()) && entity.getEyeY() < surface
                && !level.isClientSide) {
            entity.hurt(level.damageSources().drown(), 2.0F);
        }
        if (pos.equals(BlockPos.containing(entity.getX(), entity.getY() + 0.5, entity.getZ()))
                && entity.getBoundingBox().minY < surface && entity.getBoundingBox().maxY >= surface) {
            var motion = entity.getDeltaMovement();
            double drag = liquid == BetweenlandsLiquid.TAR ? 0.6 : 0.35;
            double sink = liquid == BetweenlandsLiquid.TAR ? 0.0175 : 0.01;
            entity.setDeltaMovement(motion.x * drag, motion.y * 0.8 - sink, motion.z * drag);
        }
    }

    public static boolean solidifyTar(Level level, BlockPos pos) {
        if (level.isClientSide || !level.getBlockState(pos).is(BetweenlandsLiquid.TAR.sourceBlock().getBlock())) return false;
        var solidTar = WorldgenRegistry.block("tar_solid").defaultBlockState();
        for (Direction direction : Direction.values()) {
            if (direction != Direction.DOWN && isWater(level.getBlockState(pos.relative(direction)))) {
                level.setBlockAndUpdate(pos, solidTar);
                level.levelEvent(1501, pos, 0);
                return true;
            }
        }
        if (isWater(level.getBlockState(pos.below()))) level.setBlockAndUpdate(pos.below(), solidTar);
        return false;
    }

    private static boolean isWater(BlockState state) {
        return state.liquid() && state.getFluidState().is(FluidTags.WATER);
    }
}
