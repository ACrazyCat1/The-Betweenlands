package thebetweenlands.common.inventory.container;

import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import thebetweenlands.common.inventory.InventoryPouch;
import thebetweenlands.common.registries.ItemRegistry;
import thebetweenlands.common.tile.FurnaceProcessing;

public final class DraetonInventory implements DraetonStorage {
    private final Entity owner;
    private final SimpleContainer pullers = new SimpleContainer(6);
    private final StationInventory upgrades = new StationInventory(StationMenu.DRAETON_UPGRADES);
    private final StationInventory burner = new StationInventory(StationMenu.DRAETON_BURNER);
    private final StationInventory[] furnaces = new StationInventory[4];
    private final int[] viewers = new int[4];

    public DraetonInventory(Entity owner) {
        this.owner = owner;
        for (int i = 0; i < furnaces.length; i++) furnaces[i] = new StationInventory(StationMenu.SULFUR_FURNACE);
        upgrades.addListener(changed -> {
            if (owner.level().isClientSide) return;
            for (int i = 0; i < 4; i++) {
                if (!upgrades.getItem(i).is(ItemRegistry.DRAETON_UPGRADE_FURNACE.get())) {
                    drop(furnaces[i]);
                    for (int field = 0; field < 3; field++) furnaces[i].set(field, 0);
                }
            }
        });
    }

    @Override public Entity entity() { return owner; }
    @Override public StationInventory upgrades() { return upgrades; }
    @Override public SimpleContainer pullers() { return pullers; }

    @Override
    public boolean isPuller(ItemStack stack) {
        var data = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getCompound("Entity");
        return switch (data.getString("id")) {
            case "thebetweenlands:dragonfly", "thebetweenlands:firefly", "thebetweenlands:chiromaw_tame" -> true;
            default -> false;
        };
    }

    @Override public void onPullerSlotChanged(int index) { pullers.setChanged(); }
    @Override public boolean storageInUse(int index) { return viewers[index] > 0; }
    @Override public void openStorage(Player player, int index) { viewers[index]++; }
    @Override public void closeStorage(Player player, int index) { viewers[index] = Math.max(0, viewers[index] - 1); }

    public AbstractContainerMenu menu(StationMenu kind, int id, Inventory player) {
        return switch (kind) {
            case DRAETON_UPGRADES -> new ContainerDraetonUpgrades(kind.type(), id, player, this);
            case DRAETON_BURNER -> new ContainerDraetonBurner(kind.type(), id, player, burner, this);
            default -> throw new IllegalArgumentException(kind.path());
        };
    }

    public void open(Player player, StationMenu kind) {
        if (!owner.level().isClientSide && inReach(player)) {
            player.openMenu(new SimpleMenuProvider((id, inventory, p) -> menu(kind, id, inventory),
                    Component.translatable(kind == StationMenu.DRAETON_UPGRADES ? "container.bl.draeton_inventory" : "container.bl.draeton_burner")));
        }
    }

    public boolean openUpgrade(Player player, int index) {
        if (!inReach(player) || index < 0 || index >= 4) return false;
        var stack = upgrades.getItem(index);
        if (stack.is(ItemRegistry.DRAETON_UPGRADE_CRAFTING.get())) {
            player.openMenu(new SimpleMenuProvider((id, inventory, p) -> new ContainerDraetonWorkbench(id, inventory, this, index),
                    Component.translatable("container.crafting")));
        } else if (stack.is(ItemRegistry.DRAETON_UPGRADE_FURNACE.get())) {
            var furnace = furnaces[index];
            player.openMenu(new SimpleMenuProvider((id, inventory, p) -> new ContainerDraetonFurnace(
                    StationMenu.SULFUR_FURNACE.type(), id, inventory, furnace, furnace, this, index),
                    Component.translatable("container.bl.draeton_furnace")));
        } else if (stack.is(ItemRegistry.LURKER_SKIN_POUCH.get())) {
            if (viewers[index] == 0) {
                var pouch = new InventoryPouch(stack);
                player.openMenu(new SimpleMenuProvider((id, inventory, p) ->
                        new ContainerDraetonPouch(id, inventory, pouch, this, index), pouch.getName()));
            }
        } else return false;
        return true;
    }

    public void tick(ServerLevel server) {
        for (int i = 0; i < 4; i++) {
            if (upgrades.getItem(i).is(ItemRegistry.DRAETON_UPGRADE_FURNACE.get())) FurnaceProcessing.tick(server, furnaces[i]);
        }
    }

    private void drop(SimpleContainer inventory) {
        if (inventory.isEmpty()) return;
        Containers.dropContents(owner.level(), owner.blockPosition(), inventory);
        inventory.clearContent();
    }

    public void dropAll() {
        drop(pullers);
        drop(upgrades);
        drop(burner);
        for (var furnace : furnaces) drop(furnace);
    }

    public void save(CompoundTag tag) {
        var registries = owner.registryAccess();
        ContainerHelper.saveAllItems(tag, pullers.getItems(), registries);
        var storage = new CompoundTag();
        upgrades.save(storage, registries);
        tag.put("Upgrades", storage);
        var fuel = new CompoundTag();
        burner.save(fuel, registries);
        tag.put("Burner", fuel);
        for (int i = 0; i < 4; i++) {
            var furnace = new CompoundTag();
            furnaces[i].save(furnace, registries);
            tag.put("Furnace" + i, furnace);
        }
    }

    public void load(CompoundTag tag) {
        var registries = owner.registryAccess();
        ContainerHelper.loadAllItems(tag, pullers.getItems(), registries);
        upgrades.load(tag.getCompound("Upgrades"), registries);
        burner.load(tag.getCompound("Burner"), registries);
        for (int i = 0; i < 4; i++) furnaces[i].load(tag.getCompound("Furnace" + i), registries);
    }
}
