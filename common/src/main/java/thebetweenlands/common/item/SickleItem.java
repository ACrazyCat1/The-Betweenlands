package thebetweenlands.common.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.registries.BlockRegistry;

public final class SickleItem extends Item {
    private static final TagKey<Block> HARVESTABLE = TagKey.create(Registries.BLOCK, BlockRegistry.id("sickle_harvestable"));

    public SickleItem(Properties properties) {
        super(properties);
    }

    @Override
    public boolean mineBlock(ItemStack stack, Level level, BlockState state, BlockPos pos, LivingEntity miner) {
        if (!level.isClientSide && state.is(HARVESTABLE)) {
            stack.hurtAndBreak(1, miner, EquipmentSlot.MAINHAND);
            return true;
        }
        return false;
    }
}
