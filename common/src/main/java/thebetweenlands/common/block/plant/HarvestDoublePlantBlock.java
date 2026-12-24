package thebetweenlands.common.block.plant;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import thebetweenlands.common.registries.BlockRegistry;

public final class HarvestDoublePlantBlock extends BetweenlandsDoublePlantBlock {
    private final boolean weeping;

    public HarvestDoublePlantBlock(Properties properties, boolean weeping) {
        super(properties);
        this.weeping = weeping;
    }

    @Override
    protected List<ItemStack> getDrops(BlockState state, LootParams.Builder builder) {
        List<ItemStack> drops = super.getDrops(state, builder);
        if (weeping && !drops.isEmpty()) {
            var level = builder.getLevel();
            ItemStack tool = builder.getOptionalParameter(LootContextParams.TOOL);
            int fortune = tool == null ? 0 : EnchantmentHelper.getItemEnchantmentLevel(
                    level.registryAccess().registryOrThrow(Registries.ENCHANTMENT).getHolderOrThrow(Enchantments.FORTUNE), tool);
            for (ItemStack drop : drops) {
                if (BuiltInRegistries.ITEM.getKey(drop.getItem()).equals(BlockRegistry.id("weeping_blue_petal"))) {
                    drop.setCount(1 + level.getRandom().nextInt(2 + fortune));
                }
            }
        }
        return drops;
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (!level.isClientSide) {
            boolean upper = state.getValue(BlockStateProperties.DOUBLE_BLOCK_HALF) == DoubleBlockHalf.UPPER;
            BlockPos other = upper ? pos.below() : pos.above();
            BlockState counterpart = level.getBlockState(other);
            if (counterpart.is(this) && counterpart.getValue(BlockStateProperties.DOUBLE_BLOCK_HALF) !=
                    state.getValue(BlockStateProperties.DOUBLE_BLOCK_HALF)) {
                level.setBlock(other, Blocks.AIR.defaultBlockState(), UPDATE_CLIENTS | UPDATE_KNOWN_SHAPE | UPDATE_SUPPRESS_DROPS);
            }
        }
        return super.playerWillDestroy(level, pos, state, player);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (weeping && random.nextInt(4) == 0 &&
                state.getValue(BlockStateProperties.DOUBLE_BLOCK_HALF) == DoubleBlockHalf.UPPER) {
            level.addParticle(ParticleTypes.DRIPPING_WATER, pos.getX() + 0.25 + random.nextFloat() * 0.5,
                    pos.getY() + 0.6, pos.getZ() + 0.25 + random.nextFloat() * 0.5, 0, 0, 0);
        }
    }
}
