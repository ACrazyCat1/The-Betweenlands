package thebetweenlands.common.inventory;

import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Nameable;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.common.item.EquipmentItem;

public class InventoryEquipment implements Container, Nameable {
    private final NonNullList<ItemStack> items;
    private final NonNullList<ItemStack> previous;
    private final Runnable publish;
    private int lastChangeCheck;

    public InventoryEquipment(NonNullList<ItemStack> items, Runnable publish) {
        this.items = items;
        this.publish = publish;
        previous = NonNullList.withSize(items.size(), ItemStack.EMPTY);
    }

    @Override
    public Component getName() {
        return Component.translatable("container.bl.equipment");
    }

    @Override
    public int getContainerSize() {
        return items.size();
    }

    @Override
    public boolean isEmpty() {
        for (int i = 0; i < getContainerSize(); i++) if (!items.get(i).isEmpty()) return false;
        return true;
    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        return slot >= 0 && slot < getContainerSize();
    }

    @Override
    public ItemStack getItem(int slot) {
        return slot >= 0 && slot < getContainerSize() ? items.get(slot) : ItemStack.EMPTY;
    }

    @Override
    public void setItem(int slot, ItemStack stack) {
        if (canPlaceItem(slot, stack)) {
            items.set(slot, stack);
            setChanged();
        }
    }

    @Override
    public ItemStack removeItem(int slot, int count) {
        if (getItem(slot).isEmpty()) return ItemStack.EMPTY;
        var removed = ContainerHelper.removeItem(items, slot, count);
        if (!removed.isEmpty()) setChanged();
        return removed;
    }

    @Override
    public ItemStack removeItemNoUpdate(int slot) {
        return getItem(slot).isEmpty() ? ItemStack.EMPTY : ContainerHelper.takeItem(items, slot);
    }

    @Override
    public void clearContent() {
        items.clear();
        setChanged();
    }

    @Override
    public boolean stillValid(Player player) {
        return false;
    }

    @Override
    public void setChanged() {
        publish.run();
    }

    public boolean update(LivingEntity owner) {
        boolean check = lastChangeCheck++ > 10;
        if (check) lastChangeCheck = 0;
        boolean changed = false;
        for (int i = 0; i < getContainerSize(); i++) {
            var stack = items.get(i);
            if (stack.getItem() instanceof EquipmentItem item) item.onEquipmentTick(stack, owner, this);
            if (check && !ItemStack.matches(previous.get(i), stack)) {
                previous.set(i, stack.copy());
                changed = true;
            }
        }
        return changed;
    }
}
