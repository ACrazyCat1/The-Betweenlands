package thebetweenlands.client.tab;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.BlockItemStateProperties;
import net.minecraft.world.item.component.CustomModelData;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import thebetweenlands.common.block.VariantBlock;
import thebetweenlands.common.block.terrain.BetweenlandsLogBlock;
import thebetweenlands.common.block.terrain.BetweenlandsLogBlock.Hearthgrove;
import thebetweenlands.common.block.terrain.BetweenlandsLogBlock.LogAxis;
import thebetweenlands.common.block.terrain.BlockLifeCrystalStalactite;

final class TabBlocks extends CreativeTabBetweenlands {
    TabBlocks() {
        super("block", "swamp_grass", () -> Items.GRASS_BLOCK);
    }

    @Override
    boolean matches(String path, Item item) {
        return item instanceof BlockItem;
    }

    @Override
    void addEntries(String path, Item item, CreativeModeTab.Output output) {
        if (item instanceof BlockItem blockItem) {
            BlockState state = blockItem.getBlock().defaultBlockState();
            if (state.hasProperty(VariantBlock.COLOR)) {
                String name = path.equals("samite_canvas_panel_rotated") ? "samite_canvas_panel" : path;
                addVariants(item, name, VariantBlock.COLOR, output);
                return;
            }
            if (state.hasProperty(VariantBlock.CRYSTAL)) {
                addVariants(item, path, VariantBlock.CRYSTAL, output);
                return;
            }
        }
        super.addEntries(path, item, output);
        if (path.equals("life_crystal_stalactite")) {
            output.accept(BlockLifeCrystalStalactite.oreStack(item));
        }
        if (item instanceof BlockItem blockItem && blockItem.getBlock() instanceof BetweenlandsLogBlock log
                && !path.equals("log_rotten_bark")) {
            BlockState vertical = log.defaultBlockState();
            BlockState allBark = vertical.setValue(BetweenlandsLogBlock.AXIS, LogAxis.NONE);
            if (log instanceof Hearthgrove) {
                output.accept(log.stackForState(vertical.setValue(Hearthgrove.TARRED, true)));
            }
            output.accept(log.stackForState(allBark));
            if (log instanceof Hearthgrove) {
                output.accept(log.stackForState(allBark.setValue(Hearthgrove.TARRED, true)));
            }
        }
    }

    private static <T extends Enum<T> & StringRepresentable> void addVariants(
            Item item, String path, EnumProperty<T> property, CreativeModeTab.Output output) {
        for (T value : property.getPossibleValues()) {
            ItemStack stack = new ItemStack(item);
            stack.set(DataComponents.BLOCK_STATE, BlockItemStateProperties.EMPTY.with(property, value));
            stack.set(DataComponents.CUSTOM_MODEL_DATA, new CustomModelData(value.ordinal() + 1));
            String prefix = path.equals("aspect_vial_block")
                    ? "item.thebetweenlands.aspect_vial" : "block.thebetweenlands." + path;
            stack.set(DataComponents.ITEM_NAME, Component.translatable(prefix + "." + value.getSerializedName()));
            output.accept(stack);
        }
    }
}
