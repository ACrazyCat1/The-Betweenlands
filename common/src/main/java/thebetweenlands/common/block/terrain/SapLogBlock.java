package thebetweenlands.common.block.terrain;

import java.util.List;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import thebetweenlands.common.registries.BlockRegistry;

public final class SapLogBlock extends BetweenlandsLogBlock {
    public SapLogBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected List<ItemStack> getDrops(BlockState state, LootParams.Builder builder) {
        var level = builder.getLevel();
        var enchantments = level.registryAccess().registryOrThrow(Registries.ENCHANTMENT);
        ItemStack tool = builder.getOptionalParameter(LootContextParams.TOOL);
        int fortune = 0;
        if (tool != null) {
            if (EnchantmentHelper.getItemEnchantmentLevel(enchantments.getHolderOrThrow(Enchantments.SILK_TOUCH), tool) > 0) {
                return super.getDrops(state, builder);
            }
            fortune = EnchantmentHelper.getItemEnchantmentLevel(enchantments.getHolderOrThrow(Enchantments.FORTUNE), tool);
        }
        int count = 1 + level.random.nextInt(2 + fortune);
        return List.of(new ItemStack(BuiltInRegistries.ITEM.get(BlockRegistry.id("sap_ball")), count));
    }
}
