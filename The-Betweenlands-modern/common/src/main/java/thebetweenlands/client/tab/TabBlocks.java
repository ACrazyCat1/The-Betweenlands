package thebetweenlands.client.tab;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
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
}
