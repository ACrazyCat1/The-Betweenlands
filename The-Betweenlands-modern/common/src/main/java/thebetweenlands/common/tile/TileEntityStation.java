package thebetweenlands.common.tile;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.common.fluid.BetweenlandsLiquid;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.inventory.InventoryWeedwoodWorkbench;
import thebetweenlands.common.inventory.container.*;
import thebetweenlands.common.registries.BlockRegistry;

public final class TileEntityStation extends BlockEntity implements MenuProvider {
    private final InventoryWeedwoodWorkbench grid;
    private final StationInventory machine;

    private static String path(BlockState state) {
        return BuiltInRegistries.BLOCK.getKey(state.getBlock()).getPath();
    }

    public TileEntityStation(BlockPos pos, BlockState state) {
        super(BuiltInRegistries.BLOCK_ENTITY_TYPE.get(BlockRegistry.id("station")), pos, state);
        String name = path(state);
        if (name.equals("weedwood_workbench")) {
            grid = new InventoryWeedwoodWorkbench(this);
            machine = null;
        } else {
            grid = null;
            machine = new StationInventory(StationMenu.forBlock(state), player -> !isRemoved() && player.level() == level
                    && Container.stillValidBlockEntity(this, player, 8));
            machine.addListener(ignored -> setChanged());
        }
    }

    public boolean hasTank() {
        return machine != null && (machine.kind == StationMenu.BARREL || machine.kind == StationMenu.PURIFIER
                || machine.kind == StationMenu.CENSER);
    }

    // Purifiers only accept swamp water. Barrels also allow extraction into an empty bucket.
    public boolean transferBucket(Player player) {
        if (!hasTank()) return false;
        var held = player.getMainHandItem();
        boolean purifier = machine.kind == StationMenu.PURIFIER;
        int amountField = purifier ? 0 : 1;
        int amount = machine.get(amountField);
        boolean extract = machine.kind == StationMenu.BARREL && held.is(Items.BUCKET);
        if (extract ? amount < 1000 : amount + 1000 > (purifier ? 4000 : 8000)) return false;
        for (var liquid : BetweenlandsLiquid.values()) {
            if (purifier && liquid != BetweenlandsLiquid.SWAMP_WATER) continue;
            if (machine.kind == StationMenu.CENSER && !liquid.isWater()) continue;
            int type = liquid.ordinal() + 1;
            if (!purifier && amount > 0 && machine.get(0) != type) continue;
            var bucket = liquid.source().getBucket();
            if (bucket == Items.AIR || !extract && !held.is(bucket)) continue;
            int next = amount + (extract ? -1000 : 1000);
            if (!purifier) machine.set(0, next == 0 ? 0 : type);
            machine.set(amountField, next);
            var result = new ItemStack(extract ? bucket : Items.BUCKET);
            player.setItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND, ItemUtils.createFilledResult(held, player, result));
            return true;
        }
        return false;
    }

    public void discardAlternativeOutput() {
        if (machine != null && machine.kind == StationMenu.FISH_TRIMMING_TABLE) {
            for (int part = 1; part <= 3; part++) {
                if (!machine.getItem(part).isEmpty()) {
                    machine.removeItemNoUpdate(4);
                    break;
                }
            }
        }
    }

    public SimpleContainer contents() {
        return grid == null ? machine : grid;
    }

    @Override
    public Component getDisplayName() {
        return grid != null ? grid.getName() : machine.kind.title(getBlockState());
    }

    @Override
    public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
        return grid != null ? new ContainerWeedwoodWorkbench(id, inventory, this, grid)
                : machine.kind.create(id, inventory, machine);
    }

    public static boolean ticks(BlockState state) {
        return path(state).startsWith("sulfur_furnace");
    }

    public void tick() {
        if (level instanceof ServerLevel server && machine != null) FurnaceProcessing.tick(server, machine);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        if (grid != null) ContainerHelper.saveAllItems(tag, grid.getItems(), registries);
        else machine.save(tag, registries);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (grid != null) {
            grid.getItems().clear();
            ContainerHelper.loadAllItems(tag, grid.getItems(), registries);
        } else machine.load(tag, registries);
    }
}
