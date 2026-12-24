package thebetweenlands.common.inventory.container;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import thebetweenlands.common.inventory.slot.SlotPestle;
import thebetweenlands.common.item.LegacyItem;
import thebetweenlands.common.registries.ItemRegistry;

abstract class BetweenlandsMenu extends AbstractContainerMenu {
    protected final Container contents;
    protected int playerStart;

    protected BetweenlandsMenu(MenuType<?> type, int id, Container contents, int size) {
        super(type, id);
        checkContainerSize(contents, size);
        this.contents = contents;
        if (contents instanceof net.minecraft.world.inventory.ContainerData data) addDataSlots(data);
    }

    protected final void playerSlots(Inventory inventory, int x, int y) {
        playerStart = slots.size();
        for (int i = 0; i < 36; i++) {
            addSlot(new Slot(inventory, (i + 9) % 36, x + i % 9 * 18, y + (i < 27 ? i / 9 * 18 : 58)));
        }
    }

    static ItemStack misc(int metadata) {
        return LegacyItem.setMetadata(new ItemStack(ItemRegistry.ITEMS_MISC.get()), metadata);
    }

    @Override
    public boolean stillValid(Player player) {
        return contents.stillValid(player) && (!(contents instanceof BlockEntity block)
                || Container.stillValidBlockEntity(block, player, 8));
    }

    protected boolean toMenu(ItemStack stack, int index) {
        return moveItemStackTo(stack, 0, playerStart, false);
    }

    protected final boolean switchRows(ItemStack stack, int index) {
        int hotbar = playerStart + 27;
        return index < hotbar ? moveItemStackTo(stack, hotbar, slots.size(), false)
                : moveItemStackTo(stack, playerStart, hotbar, false);
    }

    protected boolean toPlayer(ItemStack stack, int index) {
        return moveItemStackTo(stack, playerStart, slots.size(), false);
    }

    // Vanilla merges into occupied slots without checking mayPlace. Outputs and filters must
    // reject those merges too, including when the destination already holds a matching stack.
    @Override
    protected boolean moveItemStackTo(ItemStack stack, int start, int end, boolean reverse) {
        int before = stack.getCount();
        for (int pass = 0; pass < 2; pass++) {
            for (int n = 0; n < end - start && !stack.isEmpty(); n++) {
                Slot target = slots.get(reverse ? end - n - 1 : start + n);
                ItemStack current = target.getItem();
                if (!target.mayPlace(stack)) continue;
                if (pass == 0) {
                    if (current.isEmpty() || !ItemStack.isSameItemSameComponents(current, stack)) continue;
                    int count = Math.min(stack.getCount(), target.getMaxStackSize(stack) - current.getCount());
                    if (count <= 0) continue;
                    current.grow(count);
                    stack.shrink(count);
                    target.setChanged();
                } else if (current.isEmpty()) {
                    target.setByPlayer(stack.split(target.getMaxStackSize(stack)));
                    break;
                }
            }
        }
        return stack.getCount() != before;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        if (index < 0 || index >= slots.size()) return ItemStack.EMPTY;
        Slot source = slots.get(index);
        if (!source.hasItem() || !source.mayPickup(player)) return ItemStack.EMPTY;
        ItemStack stack = source.getItem();
        ItemStack original = stack.copy();
        if (source instanceof SlotPestle) SlotPestle.deactivate(stack);
        if (!(index < playerStart ? toPlayer(stack, index) : toMenu(stack, index))) return ItemStack.EMPTY;
        source.onQuickCraft(stack, original);
        if (stack.isEmpty()) source.setByPlayer(ItemStack.EMPTY);
        else source.setChanged();
        source.onTake(player, stack);
        return original;
    }
}
