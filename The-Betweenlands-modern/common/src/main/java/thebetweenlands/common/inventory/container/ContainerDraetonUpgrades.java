package thebetweenlands.common.inventory.container;

import java.util.List;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.common.inventory.slot.SlotRestrictionListNoMeta;
import thebetweenlands.common.inventory.slot.SlotRestrictionNoMeta;
import thebetweenlands.common.registries.ItemRegistry;

public final class ContainerDraetonUpgrades extends BetweenlandsMenu {
    private final DraetonStorage draeton;

    public ContainerDraetonUpgrades(MenuType<?> type, int id, Inventory player, DraetonStorage draeton) {
        super(type, id, draeton.upgrades(), 6);
        this.draeton = draeton;
        checkContainerSize(draeton.pullers(), 6);
        int[] x = {8, 30, 52, 114, 136, 158};
        int[] y = {23, 16, 12, 12, 16, 23};
        for (int i = 0; i < 6; i++) {
            addSlot(new Slot(draeton.pullers(), i, x[i], y[i]) {
                @Override
                public boolean mayPlace(ItemStack stack) {
                    return draeton.isPuller(stack);
                }

                @Override
                public void setChanged() {
                    super.setChanged();
                    draeton.onPullerSlotChanged(getContainerSlot());
                }
            });
        }
        var upgrades = List.of(new ItemStack(ItemRegistry.DRAETON_UPGRADE_CRAFTING.get()),
                new ItemStack(ItemRegistry.DRAETON_UPGRADE_FURNACE.get()), new ItemStack(ItemRegistry.LURKER_SKIN_POUCH.get()));
        for (int i = 0; i < 4; i++) {
            addSlot(new SlotRestrictionListNoMeta(contents, i, 52 + 62 * (i % 2), 53 + 57 * (i / 2), upgrades, 1) {
                @Override
                public boolean mayPickup(Player player) {
                    return !draeton.storageInUse(getContainerSlot()) && super.mayPickup(player);
                }
            });
        }
        addSlot(new SlotRestrictionNoMeta(contents, 4, 83, 81, new ItemStack(ItemRegistry.DRAETON_UPGRADE_ANCHOR.get()), 1));
        addSlot(new Slot(contents, 5, 83, 35));
        playerSlots(player, 11, 175);
    }

    @Override
    public boolean stillValid(Player player) {
        return draeton.inReach(player);
    }
}
