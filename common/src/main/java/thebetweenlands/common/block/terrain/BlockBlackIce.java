package thebetweenlands.common.block.terrain;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.registries.WorldgenRegistry;
import thebetweenlands.common.world.event.BLEnvironmentEventRegistry;

public final class BlockBlackIce extends Block {
    public BlockBlackIce(Properties properties) {
        super(properties.noOcclusion().randomTicks().noLootTable());
    }

    @Override
    protected int getLightBlock(BlockState state, BlockGetter level, BlockPos pos) {
        return 3;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!BLEnvironmentEventRegistry.isWinter(level) || level.getBrightness(LightLayer.BLOCK, pos) > 8) {
            level.setBlockAndUpdate(pos, WorldgenRegistry.block("swamp_water").defaultBlockState());
        }
    }

    @Override
    public void playerDestroy(Level level, Player player, BlockPos pos, BlockState state, BlockEntity tile, ItemStack tool) {
        super.playerDestroy(level, player, pos, state, tile, tool);
        if (level.isClientSide) return;
        var silk = level.registryAccess().registryOrThrow(Registries.ENCHANTMENT).getHolderOrThrow(Enchantments.SILK_TOUCH);
        if (EnchantmentHelper.getItemEnchantmentLevel(silk, tool) > 0) {
            popResource(level, pos, new ItemStack(this));
        } else {
            var below = level.getBlockState(pos.below());
            if (below.blocksMotion() || !below.getFluidState().isEmpty()) {
                level.setBlockAndUpdate(pos, WorldgenRegistry.block("swamp_water").defaultBlockState());
            }
        }
    }
}
